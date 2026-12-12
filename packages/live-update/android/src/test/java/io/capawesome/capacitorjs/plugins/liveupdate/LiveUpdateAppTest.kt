package io.capawesome.capacitorjs.plugins.liveupdate

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class LiveUpdateAppTest {

    @Test
    fun requireValidAppId_acceptsOnlyUuid() {
        val appId = "00000000-0000-0000-0000-000000000001"
        assertEquals(appId, LiveUpdateApp.requireValidAppId(appId))

        listOf("..", "a/b", "$appId/..", " $appId").forEach { invalidAppId ->
            assertThrows(invalidAppId, Exception::class.java) { LiveUpdateApp.requireValidAppId(invalidAppId) }
        }
    }
}
