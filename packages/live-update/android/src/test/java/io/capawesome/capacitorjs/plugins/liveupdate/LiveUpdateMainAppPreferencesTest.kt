package io.capawesome.capacitorjs.plugins.liveupdate

import android.content.ContextWrapper
import android.content.SharedPreferences
import com.getcapacitor.Bridge
import com.getcapacitor.plugin.WebView
import io.capawesome.capacitorjs.plugins.liveupdate.classes.UpdateFailure
import io.capawesome.capacitorjs.plugins.liveupdate.enums.FailureReason
import java.io.File
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class LiveUpdateMainAppPreferencesTest {

    private val bundlesDirectory = File("bundles")
    private val context = object : ContextWrapper(null) {
        private val sharedPreferencesByName = mutableMapOf<String, SharedPreferences>()

        override fun getSharedPreferences(name: String, mode: Int): SharedPreferences = sharedPreferencesByName.getOrPut(name) { FakeSharedPreferences() }
    }
    private val legacySettings = context.getSharedPreferences(LiveUpdatePlugin.SHARED_PREFERENCES_NAME, 0)
    private val webViewSettings = context.getSharedPreferences(WebView.WEBVIEW_PREFS_NAME, 0)

    @Test
    fun bundleId_isReadFromAndWrittenToServerPathOfCapacitor() {
        val preferences = LiveUpdateMainAppPreferences(context, bundlesDirectory)

        preferences.setBundleId("bundle-1")
        assertEquals(File(bundlesDirectory, "bundle-1").path, webViewSettings.getString(WebView.CAP_SERVER_PATH, null))
        assertEquals("bundle-1", preferences.getBundleId())

        preferences.setBundleId(null)
        assertEquals(Bridge.DEFAULT_WEB_ASSET_DIR, webViewSettings.getString(WebView.CAP_SERVER_PATH, null))
        assertNull(preferences.getBundleId())

        webViewSettings.edit().putString(WebView.CAP_SERVER_PATH, "").commit()
        assertNull(preferences.getBundleId())
    }

    @Test
    fun previousBundleIdBlockedBundleIdsAndPendingFailure_areReadFromAndWrittenToOldKeys() {
        val preferences = LiveUpdateMainAppPreferences(context, bundlesDirectory)
        val failure = UpdateFailure().setAppId("app-1").setBundleId("bundle-1").setReason(FailureReason.READINESS_TIMED_OUT)

        preferences.setPreviousBundleId("bundle-1")
        assertEquals("bundle-1", legacySettings.getString("previousBundleId", null))
        assertEquals("bundle-1", preferences.getPreviousBundleId())

        legacySettings.edit().putString("blockedBundleIds", "bundle-2,bundle-3").apply()
        assertEquals(listOf("bundle-2", "bundle-3"), preferences.getBlockedBundleIds())
        preferences.addBlockedBundleId("bundle-4")
        assertEquals("bundle-2,bundle-3,bundle-4", legacySettings.getString("blockedBundleIds", null))
        preferences.clearBlockedBundleIds()
        assertNull(legacySettings.getString("blockedBundleIds", null))

        preferences.trySetPendingFailure(failure)
        assertEquals(failure, UpdateFailure.parse(legacySettings.getString("pendingFailure", null)))
        assertEquals(failure, preferences.getPendingFailure())
        preferences.removeReportedFailure(failure)
        assertNull(legacySettings.getString("pendingFailure", null))
    }
}
