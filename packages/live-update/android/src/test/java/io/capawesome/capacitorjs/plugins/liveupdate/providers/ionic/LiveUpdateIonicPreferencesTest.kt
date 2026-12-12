package io.capawesome.capacitorjs.plugins.liveupdate.providers.ionic

import io.capawesome.capacitorjs.plugins.liveupdate.FakeSharedPreferences
import org.junit.Assert.assertEquals
import org.junit.Test

class LiveUpdateIonicPreferencesTest {

    private val appId = "00000000-0000-0000-0000-000000000001"
    private val otherAppId = "00000000-0000-0000-0000-000000000002"
    private val sharedPreferences = FakeSharedPreferences()
    private val preferences = LiveUpdateIonicPreferences(sharedPreferences, appId)

    @Test
    fun getLegacyBundleIds_returnsBundleIdsOfOwnAppIdOnly() {
        sharedPreferences.edit()
            .putString("lastSyncedBundleId.$appId", "bundle-1")
            .putString("lastSyncedBundleId.$appId.production", "bundle-2")
            .putStringSet("supersededBundleIds.$appId.production", setOf("bundle-3"))
            .putString("lastSyncedBundleId.$otherAppId", "bundle-4")
            .putStringSet("supersededBundleIds.$otherAppId.production", setOf("bundle-5"))
            .apply()

        assertEquals(setOf("bundle-1", "bundle-2", "bundle-3"), preferences.getLegacyBundleIds())
    }
}
