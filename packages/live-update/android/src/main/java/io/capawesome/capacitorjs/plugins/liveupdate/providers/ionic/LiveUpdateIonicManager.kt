package io.capawesome.capacitorjs.plugins.liveupdate.providers.ionic

import android.content.Context
import com.getcapacitor.Logger
import io.capawesome.capacitorjs.plugins.liveupdate.LiveUpdate
import io.capawesome.capacitorjs.plugins.liveupdate.LiveUpdateApp
import io.capawesome.capacitorjs.plugins.liveupdate.LiveUpdateAppConfig
import io.capawesome.capacitorjs.plugins.liveupdate.LiveUpdateConfig
import io.capawesome.capacitorjs.plugins.liveupdate.LiveUpdatePlugin
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.SyncResult
import io.capawesome.capacitorjs.plugins.liveupdate.interfaces.NonEmptyCallback
import io.ionic.liveupdateprovider.MetadataSyncResult
import io.ionic.liveupdateprovider.ProviderError
import io.ionic.liveupdateprovider.ProviderManager
import io.ionic.liveupdateprovider.ProviderSyncResult
import java.io.File
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine
import org.json.JSONObject

/**
 * Ionic Live Update Provider manager backed by the Capawesome live update plugin.
 *
 * The manager is a thin adapter around one [LiveUpdateApp]. The app keeps its bundles in its own folder
 * and its state per app ID, so a portal never touches the state of the main web app. All managers with
 * the same app ID share the same bundle.
 *
 * Provider configuration keys (V1):
 * - `appId`: Capawesome Cloud app UUID. Falls back to the given [LiveUpdate]. Required in either.
 * - `channel` (optional): channel to sync. Falls back to the channel of the given [LiveUpdate], or else to
 *   the native channel of the host app.
 * - `publicKey`, `serverDomain`, `httpTimeout` (optional): same as the plugin config. Fall back to the
 *   config of the given [LiveUpdate].
 * - `versionCode` (optional): replaces the version code of the host app in every check. A new value
 *   resets the bundle of the app.
 * - `versionName` (optional): replaces the version name of the host app in every check. A new value
 *   resets the bundle of the app.
 */
class LiveUpdateIonicManager : ProviderManager {

    companion object {
        @Throws(ProviderError.InvalidConfiguration::class)
        private fun createLiveUpdateApp(context: Context, config: LiveUpdateAppConfig): LiveUpdateApp {
            try {
                return LiveUpdateApp(context.applicationContext, config)
            } catch (exception: Exception) {
                throw ProviderError.InvalidConfiguration(exception.message ?: LiveUpdatePlugin.ERROR_UNKNOWN_ERROR, exception)
            }
        }

        @Throws(ProviderError.InvalidConfiguration::class)
        private inline fun <reified T> getOptionalValue(configuration: Map<String, *>, key: String): T? {
            val value = configuration[key] ?: return null
            return value as? T ?: throw ProviderError.InvalidConfiguration("$key has an invalid type.")
        }

        @Throws(ProviderError.InvalidConfiguration::class)
        private fun requireAppId(appId: String?): String {
            if (appId.isNullOrEmpty()) {
                throw ProviderError.InvalidConfiguration(LiveUpdatePlugin.ERROR_APP_ID_MISSING)
            }
            return appId
        }

        /**
         * Deletes the bundles that older versions of this manager stored in the bundles folder of the main
         * web app, unless the main web app uses them.
         */
        private fun tryDeleteLegacyBundles(context: Context, appId: String, tryDeleteUnusedBundle: (bundleId: String) -> Unit) {
            val sharedPreferences =
                context.applicationContext.getSharedPreferences(LiveUpdateIonicPreferences.SHARED_PREFERENCES_NAME, Context.MODE_PRIVATE)
            val preferences = LiveUpdateIonicPreferences(sharedPreferences, appId)
            try {
                preferences.getLegacyBundleIds().forEach { tryDeleteUnusedBundle(it) }
                preferences.removeLegacyBundleIds()
            } catch (exception: Exception) {
                Logger.warn(LiveUpdatePlugin.TAG, "Failed to delete the bundles of older versions: ${exception.message}")
            }
        }
    }

    override val latestAppDirectory: File?
        get() = app.bundleDirectory

    private val app: LiveUpdateApp
    private val channel: String?

    @Throws(ProviderError.InvalidConfiguration::class)
    constructor(context: Context, configuration: Map<String, *>, liveUpdate: LiveUpdate) {
        val appId = requireAppId(configuration["appId"] as? String ?: liveUpdate.appId)
        channel = configuration["channel"] as? String ?: liveUpdate.channel
        app = createLiveUpdateApp(context, buildAppConfig(configuration = configuration, appId = appId, channel = channel, fallbackConfig = liveUpdate.config))
        tryDeleteLegacyBundles(context, appId) { liveUpdate.tryDeleteUnusedBundle(it) }
    }

    /**
     * Creates a manager without a running Capacitor plugin, e.g. for Ionic Portals hosts
     * that construct the manager directly and attach it to a Portal via
     * `setLiveUpdateProviderManager(...)`. All values come from the configuration map. Only the channel
     * falls back to the native channel of the host app.
     */
    @Throws(ProviderError.InvalidConfiguration::class)
    constructor(context: Context, configuration: Map<String, *>) {
        val appId = requireAppId(configuration["appId"] as? String)
        channel = configuration["channel"] as? String ?: LiveUpdate.getNativeChannel(context)
        app = createLiveUpdateApp(context, buildAppConfig(configuration = configuration, appId = appId, channel = channel, fallbackConfig = LiveUpdateConfig()))
        tryDeleteLegacyBundles(context, appId) { LiveUpdateApp.tryDeleteUnusedMainBundle(context, it) }
    }

    override suspend fun sync(): ProviderSyncResult? {
        try {
            val result = syncApp()
            val bundleId = result.nextBundleId ?: return null
            return MetadataSyncResult(buildMetadata(bundleId, result.customProperties))
        } catch (exception: Exception) {
            Logger.error(LiveUpdatePlugin.TAG, "Ionic provider sync failed: ${exception.message}", exception)
            throw exception
        }
    }

    /**
     * A value that the configuration map does not set falls back to the given config. Only `versionCode`
     * and `versionName` come from the map alone.
     */
    @Throws(ProviderError.InvalidConfiguration::class)
    private fun buildAppConfig(configuration: Map<String, *>, appId: String, channel: String?, fallbackConfig: LiveUpdateConfig): LiveUpdateAppConfig {
        val config = LiveUpdateAppConfig(appId)
        channel?.let { config.setChannel(it) }
        (getOptionalValue<String>(configuration, "publicKey") ?: fallbackConfig.publicKey)?.let { config.setPublicKey(it) }
        (getOptionalValue<String>(configuration, "serverDomain") ?: fallbackConfig.serverDomain)?.let { config.setServerDomain(it) }
        config.setHttpTimeout(getOptionalValue<Number>(configuration, "httpTimeout")?.toInt() ?: fallbackConfig.httpTimeout)
        getOptionalValue<String>(configuration, "versionCode")?.let { config.setVersionCode(it) }
        getOptionalValue<String>(configuration, "versionName")?.let { config.setVersionName(it) }
        return config
    }

    private fun buildMetadata(bundleId: String, customProperties: JSONObject?): Map<String, Any> {
        val metadata = mutableMapOf<String, Any>("bundleId" to bundleId)
        channel?.let { metadata["channel"] = it }
        customProperties?.let {
            val customPropertiesMap = jsonObjectToMap(it)
            if (customPropertiesMap.isNotEmpty()) {
                metadata["customProperties"] = customPropertiesMap
            }
        }
        return metadata
    }

    private fun jsonObjectToMap(jsonObject: JSONObject): Map<String, Any> {
        val map = mutableMapOf<String, Any>()
        val keys = jsonObject.keys()
        while (keys.hasNext()) {
            val key = keys.next()
            val value = jsonObject.opt(key)
            if (value != null && value != JSONObject.NULL) {
                map[key] = value
            }
        }
        return map
    }

    private suspend fun syncApp(): SyncResult = suspendCoroutine { continuation ->
        app.sync(
            object : NonEmptyCallback<SyncResult> {
                override fun success(result: SyncResult) = continuation.resume(result)

                override fun error(exception: Exception) = continuation.resumeWithException(exception)
            }
        )
    }
}
