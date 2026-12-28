package io.capawesome.capacitorjs.plugins.liveupdate

import java.io.IOException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import okhttp3.Protocol
import okhttp3.Request
import okhttp3.Response
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class LiveUpdateHttpClientTest {

    private val url = "https://files.example.com/index.html"
    private val userAgentPattern = Regex("""^capawesome-capacitor-live-update/\d+\.\d+\.\d+(-[0-9A-Za-z.-]+)? \(android\)$""")
    private lateinit var httpClient: LiveUpdateHttpClient

    @Before
    fun setUp() {
        httpClient = LiveUpdateHttpClient(LiveUpdateConfig())
        httpClient.setDeviceId("device-1")
    }

    @Test
    fun buildRequest_carriesUserAgentAndNoDeviceId() {
        val request = httpClient.buildRequest(url)

        assertUserAgent(request)
        assertNull(request.header("X-Capawesome-Device-Id"))
    }

    @Test
    fun buildPostRequest_carriesUserAgentAndNoDeviceId() {
        val request = httpClient.buildPostRequest(url, JSONObject())

        assertUserAgent(request)
        assertNull(request.header("X-Capawesome-Device-Id"))
    }

    @Test
    fun buildRequestWithDeviceId_carriesUserAgentAndDeviceId() {
        val request = httpClient.buildRequestWithDeviceId(url)

        assertUserAgent(request)
        assertEquals("device-1", request.header("X-Capawesome-Device-Id"))
    }

    @Test
    fun buildRequestWithoutCompression_acceptsOnlyTheIdentityEncoding() {
        val request = httpClient.buildRequestWithoutCompression(url)

        assertEquals("identity", request.header("Accept-Encoding"))
    }

    @Test
    fun isRetryable_acceptsALostConnectionButNoTimeout() {
        assertTrue(LiveUpdateHttpClient.isRetryable(IOException("unexpected end of stream")))
        assertTrue(LiveUpdateHttpClient.isRetryable(UnknownHostException()))
        assertFalse(LiveUpdateHttpClient.isRetryable(SocketTimeoutException()))
    }

    @Test
    fun isRetryable_acceptsOnlyServerErrors() {
        assertTrue(LiveUpdateHttpClient.isRetryable(buildResponse(500)))
        assertTrue(LiveUpdateHttpClient.isRetryable(buildResponse(599)))
        assertFalse(LiveUpdateHttpClient.isRetryable(buildResponse(200)))
        assertFalse(LiveUpdateHttpClient.isRetryable(buildResponse(404)))
    }

    private fun assertUserAgent(request: Request) {
        val userAgent = request.header("User-Agent")
        assertEquals("capawesome-capacitor-live-update/${LiveUpdatePlugin.VERSION} (android)", userAgent)
        assertTrue(userAgentPattern.matches(userAgent.orEmpty()))
    }

    private fun buildResponse(code: Int): Response {
        val request = httpClient.buildRequest(url)
        return Response.Builder().request(request).protocol(Protocol.HTTP_2).code(code).message("").build()
    }
}
