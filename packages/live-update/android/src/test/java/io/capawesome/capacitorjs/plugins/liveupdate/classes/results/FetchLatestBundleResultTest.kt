package io.capawesome.capacitorjs.plugins.liveupdate.classes.results

import io.capawesome.capacitorjs.plugins.liveupdate.classes.api.CreateCheckResponse
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test

class FetchLatestBundleResultTest {

    private val downloadFields = listOf("artifactType", "checksum", "downloadUrl", "signature")

    @Test
    fun toJSObject_carriesDownloadFieldsOnlyForSelfHostedBundle() {
        val selfHostedBundle = JSONObject()
            .put("id", "bundle-1")
            .put("artifactType", "zip")
            .put("url", "https://downloads.example.org/bundles/1.0.0.zip")
            .put("checksum", "abc123")
            .put("signature", "c2lnbmF0dXJl")
        val cloudBundle = JSONObject()
            .put("id", "bundle-2")
            .put("artifactType", "zip")
            .put("legacyUrl", "https://legacy.example.com/bundles/bundle-2.zip")
            .put("urlTemplate", "https://files.example.com/artifacts/{checksum}")
            .put("checksum", "def456")
            .put("signature", "c2lnbmF0dXJl")

        val selfHostedResult = FetchLatestBundleResult(parseAvailableResponse(selfHostedBundle)).toJSObject()
        val cloudResult = FetchLatestBundleResult(parseAvailableResponse(cloudBundle)).toJSObject()

        assertEquals("zip", selfHostedResult.getString("artifactType"))
        assertEquals("abc123", selfHostedResult.getString("checksum"))
        assertEquals("https://downloads.example.org/bundles/1.0.0.zip", selfHostedResult.getString("downloadUrl"))
        assertEquals("c2lnbmF0dXJl", selfHostedResult.getString("signature"))
        assertEquals("bundle-2", cloudResult.getString("bundleId"))
        downloadFields.forEach { assertFalse(it, cloudResult.has(it)) }
    }

    private fun parseAvailableResponse(bundle: JSONObject): CreateCheckResponse {
        val body = JSONObject().put("result", "available").put("bundle", bundle)
        return CreateCheckResponse.parse(200, null, body.toString())
    }
}
