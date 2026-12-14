package io.capawesome.capacitorjs.plugins.liveupdate

import io.capawesome.capacitorjs.plugins.liveupdate.classes.SignatureVerificationFailure
import io.capawesome.capacitorjs.plugins.liveupdate.classes.UpdateFailure
import io.capawesome.capacitorjs.plugins.liveupdate.enums.FailureReason
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class LiveUpdateAppPreferencesTest {

    private val appId = "00000000-0000-0000-0000-000000000001"
    private val sharedPreferences = FakeSharedPreferences()
    private val preferences = LiveUpdateAppPreferences(sharedPreferences, appId)

    @Test
    fun resetBundleIdIfNativeVersionChanged_removesBundleIdOnlyIfNativeVersionChanged() {
        preferences.resetBundleIdIfNativeVersionChanged("1.0.0 (1)")
        preferences.setBundleId("bundle-1")
        preferences.trySetPendingFailure(UpdateFailure().setAppId(appId).setBundleId("bundle-2").setReason(FailureReason.READINESS_TIMED_OUT))
        assertEquals("bundle-1", preferences.getBundleId())

        preferences.resetBundleIdIfNativeVersionChanged("1.0.0 (1)")
        assertEquals("bundle-1", preferences.getBundleId())

        preferences.resetBundleIdIfNativeVersionChanged("1.0.1 (2)")
        assertNull(preferences.getBundleId())
    }

    @Test
    fun getBundleId_readsUnreadableRecordAsEmpty() {
        sharedPreferences.edit().putString(appId, "not json").apply()
        assertNull(preferences.getBundleId())

        sharedPreferences.edit().putString(appId, """{"version":2,"bundleId":"bundle-1"}""").apply()
        assertNull(preferences.getBundleId())
    }

    @Test
    fun trySetSignatureVerificationFailure_replacesFailureAndKeepsOtherFieldsOfRecordWithoutIt() {
        val recordOfVersion900 = """{"version":1,"blockedBundleIds":["bundle-0"],"bundleId":"bundle-1","pendingFailure":{"appId":"$appId","bundleId":"bundle-2","reason":"readiness_timed_out"},"previousBundleId":"bundle-2"}"""
        sharedPreferences.edit().putString(appId, recordOfVersion900).apply()
        assertNull(preferences.getSignatureVerificationFailure())

        preferences.trySetSignatureVerificationFailure(SignatureVerificationFailure().setBundleId("bundle-3").setPublicKey("key-1"))
        preferences.trySetSignatureVerificationFailure(SignatureVerificationFailure().setBundleId("bundle-4").setPublicKey("key-2"))
        assertEquals("bundle-4", preferences.getSignatureVerificationFailure()?.bundleId)
        assertEquals("key-2", preferences.getSignatureVerificationFailure()?.publicKey)
        assertEquals(listOf("bundle-0"), preferences.getBlockedBundleIds())
        assertEquals("bundle-1", preferences.getBundleId())
        assertEquals(UpdateFailure().setAppId(appId).setBundleId("bundle-2").setReason(FailureReason.READINESS_TIMED_OUT), preferences.getPendingFailure())
        assertEquals("bundle-2", preferences.getPreviousBundleId())
    }
}
