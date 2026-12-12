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
 * - `appId` (optional): Capawesome Cloud app UUID. Falls back to the plugin config. Required in either.
 * - `channel` (optional): channel to sync. Falls back to the plugin config.
 * - `publicKey`, `serverDomain`, `httpTimeout` (optional): same as the plugin config. Fall back to the
 *   config of the given [LiveUpdate] instance.
 * - `versionName` (optional): replaces the version name of the host app in every check. A new value
 *   resets the bundle of the app.
 */
class LiveUpdateIonicManager
@Throws(ProviderError.InvalidConfiguration::class)
constructor(context: Context, configuration: Map<String, *>, private val liveUpdate: LiveUpdate) : ProviderManager {

    /**
     * Creates a manager without a running Capacitor plugin, e.g. for Ionic Portals hosts
     * that construct the manager directly and attach it to a Portal via
     * `setLiveUpdateProviderManager(...)`. All values come from the configuration map. The headless
     * [LiveUpdate] instance with the default config only deletes the bundles of older versions.
     */
    @Throws(ProviderError.InvalidConfiguration::class)
    constructor(
        context: Context,
        configuration: Map<String, *>
    ) : this(context, configuration, LiveUpdate(LiveUpdateConfig(), context.applicationContext))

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
    }

    override val latestAppDirectory: File?
        get() = app.bundleDirectory

    private val app: LiveUpdateApp
    private val channel: String? = configuration["channel"] as? String ?: liveUpdate.channel
    private val preferences: LiveUpdateIonicPreferences

    init {
        val appId = configuration["appId"] as? String ?: liveUpdate.appId
        if (appId.isNullOrEmpty()) {
            throw ProviderError.InvalidConfiguration(LiveUpdatePlugin.ERROR_APP_ID_MISSING)
        }
        app = createLiveUpdateApp(context, buildAppConfig(configuration, appId))
        val sharedPreferences =
            context.applicationContext.getSharedPreferences(LiveUpdateIonicPreferences.SHARED_PREFERENCES_NAME, Context.MODE_PRIVATE)
        preferences = LiveUpdateIonicPreferences(sharedPreferences, appId)
        tryDeleteLegacyBundles()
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

    @Throws(ProviderError.InvalidConfiguration::class)
    private fun buildAppConfig(configuration: Map<String, *>, appId: String): LiveUpdateAppConfig {
        val config = LiveUpdateAppConfig(appId)
        channel?.let { config.setChannel(it) }
        (getOptionalValue<String>(configuration, "publicKey") ?: liveUpdate.config.publicKey)?.let { config.setPublicKey(it) }
        (getOptionalValue<String>(configuration, "serverDomain") ?: liveUpdate.config.serverDomain)?.let { config.setServerDomain(it) }
        config.setHttpTimeout(getOptionalValue<Number>(configuration, "httpTimeout")?.toInt() ?: liveUpdate.config.httpTimeout)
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

    /**
     * Deletes the bundles that older versions of this manager stored in the bundles folder of the main
     * web app, unless the main web app uses them.
     */
    private fun tryDeleteLegacyBundles() {
        preferences.getLegacyBundleIds().forEach { liveUpdate.tryDeleteUnusedBundle(it) }
        preferences.removeLegacyBundleIds()
    }
}
