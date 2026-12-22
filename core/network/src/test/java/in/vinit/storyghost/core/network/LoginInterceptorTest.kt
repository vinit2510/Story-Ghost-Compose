package `in`.vinit.storyghost.core.network

import android.content.Context
import `in`.vinit.storyghost.core.common.storage.LocalStorage
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import io.mockk.slot
import kotlinx.coroutines.flow.flowOf
import okhttp3.Interceptor
import okhttp3.Protocol
import okhttp3.Request
import okhttp3.Response
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import java.util.Base64

class LoginInterceptorTest {

    private val localStorage: LocalStorage = mockk(relaxed = true)
    private val context: Context = mockk(relaxed = true)
    private lateinit var interceptor: LoginInterceptor

    @Before
    fun setUp() {
        interceptor = LoginInterceptor(localStorage, context)
    }

    @Test
    fun `intercept injects official Android App ID, capabilities, connection type, and WWW claim`() {
        coEvery { localStorage.getCookie() } returns flowOf("datr=123; ds_user_id=8329; sessionid=8329%3Aabc")
        coEvery { localStorage.getCsrfToken() } returns flowOf("csrf_token_val")
        coEvery { localStorage.getUserId() } returns flowOf("8329")
        coEvery { localStorage.getSessionId() } returns flowOf("8329%3Aabc")

        val chain = mockk<Interceptor.Chain>()
        val request = Request.Builder()
            .url("https://i.instagram.com/api/v1/highlights/123/highlights_tray/")
            .build()
        val requestSlot = slot<Request>()

        every { chain.request() } returns request
        every { chain.proceed(capture(requestSlot)) } answers {
            Response.Builder()
                .request(requestSlot.captured)
                .protocol(Protocol.HTTP_1_1)
                .code(200)
                .message("OK")
                .build()
        }

        interceptor.intercept(chain)

        val captured = requestSlot.captured
        assertEquals("567067343352427", captured.header("X-IG-App-ID"))
        assertEquals("36789ff", captured.header("X-IG-Capabilities"))
        assertEquals("WIFI", captured.header("X-IG-Connection-Type"))
        assertEquals("0", captured.header("X-IG-WWW-Claim"))
        assertEquals("android-8329", captured.header("X-IG-Android-ID"))
        assertEquals("csrf_token_val", captured.header("X-CSRFToken"))

        val authHeader = captured.header("Authorization")
        assertNotNull(authHeader)
        assertTrue(authHeader!!.startsWith("Bearer IGT:2:"))
        val payloadB64 = authHeader.removePrefix("Bearer IGT:2:")
        val decodedJson = String(Base64.getDecoder().decode(payloadB64), Charsets.UTF_8)
        assertEquals("""{"ds_user_id":"8329","sessionid":"8329:abc"}""", decodedJson)
    }

    @Test
    fun `intercept clears authentication on 401 response`() {
        coEvery { localStorage.getCookie() } returns flowOf(null)
        coEvery { localStorage.getCsrfToken() } returns flowOf(null)
        coEvery { localStorage.getUserId() } returns flowOf(null)
        coEvery { localStorage.getSessionId() } returns flowOf(null)

        val chain = mockk<Interceptor.Chain>()
        val request = Request.Builder()
            .url("https://i.instagram.com/api/v1/friendships/123/following/")
            .build()

        every { chain.request() } returns request
        every { chain.proceed(any()) } returns Response.Builder()
            .request(request)
            .protocol(Protocol.HTTP_1_1)
            .code(401)
            .message("Unauthorized")
            .build()

        interceptor.intercept(chain)

        coVerify(exactly = 1) { localStorage.clearAuthentication() }
    }
}
