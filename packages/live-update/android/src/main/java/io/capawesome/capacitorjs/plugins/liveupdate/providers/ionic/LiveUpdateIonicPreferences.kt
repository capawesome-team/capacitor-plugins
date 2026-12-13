package io.capawesome.capacitorjs.plugins.liveupdate.providers.ionic

import android.content.SharedPreferences

/**
 * The state that older versions stored per manager, under the state key `<appId>` or `<appId>.<channel>`.
 * It is only read to delete the bundles of these versions.
 */
class LiveUpdateIonicPreferences(private val sharedPreferences: SharedPreferences, private val appId: String) {

    companion object {
        const val SHARED_PREFERENCES_NAME = "CapawesomeLiveUpdateIonicProvider"
        private const val LAST_SYNCED_BUNDLE_ID_PREFIX = "lastSyncedBundleId."
        private const val LAST_VERSION_CODE_PREFIX = "lastVersionCode."
        private const val SUPERSEDED_BUNDLE_IDS_PREFIX = "supersededBundleIds."
    }

    /**
     * @return The last synced and the superseded bundle IDs of this app ID, with and without a channel.
     */
    fun getLegacyBundleIds(): Set<String> {
        val lastSyncedBundleIds = getValuesOfAppId(LAST_SYNCED_BUNDLE_ID_PREFIX).filterIsInstance<String>()
        val supersededBundleIds = getValuesOfAppId(SUPERSEDED_BUNDLE_IDS_PREFIX).filterIsInstance<Set<*>>().flatten().filterIsInstance<String>()
        return (lastSyncedBundleIds + supersededBundleIds).toSet()
    }

    /**
     * Removes every key of this app ID that older versions stored.
     */
    fun removeLegacyBundleIds() {
        val prefixes = listOf(LAST_SYNCED_BUNDLE_ID_PREFIX, LAST_VERSION_CODE_PREFIX, SUPERSEDED_BUNDLE_IDS_PREFIX)
        val editor = sharedPreferences.edit()
        sharedPreferences.all.keys
            .filter { key -> prefixes.any { prefix -> isKeyOfAppId(key = key, prefix = prefix) } }
            .forEach { editor.remove(it) }
        editor.apply()
    }

    private fun getValuesOfAppId(prefix: String): Collection<Any?> = sharedPreferences.all.filterKeys { isKeyOfAppId(key = it, prefix = prefix) }.values

    private fun isKeyOfAppId(key: String, prefix: String): Boolean = key == prefix + appId || key.startsWith("$prefix$appId.")
}
