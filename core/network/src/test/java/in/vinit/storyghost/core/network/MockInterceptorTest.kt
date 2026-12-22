package `in`.vinit.storyghost.core.network

import android.content.Context
import `in`.vinit.storyghost.config.AppConfig
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import okhttp3.Interceptor
import okhttp3.Request
import okhttp3.Response
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Before
import org.junit.Test
import java.io.ByteArrayInputStream

class MockInterceptorTest {

    private val context: Context = mockk(relaxed = true)
    private val appConfig: AppConfig = mockk(relaxed = true)
    private lateinit var interceptor: MockInterceptor

    @Before
    fun setUp() {
        every { appConfig.isMock } returns true
        every { appConfig.mockUserId } returns ""
        every { appConfig.mockSessionId } returns ""
        interceptor = MockInterceptor(context, appConfig)
    }

    @Test
    fun `intercept returns mock response for users search endpoint when isMock true and valid cookie present`() {
        val mockJson = """{"users": []}"""
        every { context.assets.open("mock_search_user.json") } returns ByteArrayInputStream(mockJson.toByteArray())

        val chain = mockk<Interceptor.Chain>()
        val request = Request.Builder()
            .url("https://example.com/api/v1/users/search/?q=test")
            .header("Cookie", "sessionid=test_123; ds_user_id=test_456")
            .build()

        every { chain.request() } returns request

        val response: Response = interceptor.intercept(chain)

        assertNotNull(response)
        assertEquals(200, response.code)
        assertEquals(mockJson, response.body.string())
        verify(exactly = 0) { chain.proceed(any()) }
    }

    @Test
    fun `intercept returns 401 unauthorized response when isMock true and cookie is missing`() {
        val chain = mockk<Interceptor.Chain>()
        val request = Request.Builder()
            .url("https://example.com/api/v1/users/search/?q=test")
            .build()

        every { chain.request() } returns request

        val response: Response = interceptor.intercept(chain)

        assertNotNull(response)
        assertEquals(401, response.code)
        assertNotNull(response.body)
        verify(exactly = 0) { chain.proceed(any()) }
    }

    @Test
    fun `intercept returns mock response when isMock false and exact mock cookie matches`() {
        every { appConfig.isMock } returns false
        every { appConfig.mockUserId } returns "10000000001"
        every { appConfig.mockSessionId } returns "mock_session_token_abc=1"

        val mockJson = """{"users": []}"""
        every { context.assets.open("mock_search_user.json") } returns ByteArrayInputStream(mockJson.toByteArray())

        val chain = mockk<Interceptor.Chain>()
        val request = Request.Builder()
            .url("https://example.com/api/v1/users/search/?q=test")
            .header("Cookie", "ds_user_id=10000000001; csrftoken=any_csrf; sessionid=mock_session_token_abc=1;")
            .build()

        every { chain.request() } returns request

        val response: Response = interceptor.intercept(chain)

        assertEquals(200, response.code)
        assertEquals(mockJson, response.body.string())
        verify(exactly = 0) { chain.proceed(any()) }
    }

    @Test
    fun `intercept passes through when isMock false and only ds_user_id matches`() {
        every { appConfig.isMock } returns false
        every { appConfig.mockUserId } returns "10000000001"
        every { appConfig.mockSessionId } returns "mock_session_token_abc"

        val chain = mockk<Interceptor.Chain>()
        val request = Request.Builder()
            .url("https://example.com/api/v1/users/search/?q=test")
            .header("Cookie", "ds_user_id=10000000001; sessionid=different_session")
            .build()
        val expectedResponse = mockk<Response>()

        every { chain.request() } returns request
        every { chain.proceed(request) } returns expectedResponse

        val response = interceptor.intercept(chain)

        assertEquals(expectedResponse, response)
        verify(exactly = 1) { chain.proceed(request) }
    }

    @Test
    fun `intercept passes through when isMock false and real cookie is used`() {
        every { appConfig.isMock } returns false
        every { appConfig.mockUserId } returns "10000000001"
        every { appConfig.mockSessionId } returns "mock_session_token_abc"

        val chain = mockk<Interceptor.Chain>()
        val request = Request.Builder()
            .url("https://example.com/api/v1/highlights/123/highlights_tray/")
            .header("Cookie", "ds_user_id=999999; sessionid=real_session")
            .build()
        val expectedResponse = mockk<Response>()

        every { chain.request() } returns request
        every { chain.proceed(request) } returns expectedResponse

        val response = interceptor.intercept(chain)

        assertEquals(expectedResponse, response)
        verify(exactly = 1) { chain.proceed(request) }
    }

    @Test
    fun `intercept passes through when isMock false and mock config is blank`() {
        every { appConfig.isMock } returns false
        every { appConfig.mockUserId } returns ""
        every { appConfig.mockSessionId } returns ""

        val chain = mockk<Interceptor.Chain>()
        val request = Request.Builder()
            .url("https://example.com/api/v1/friendships/123/following/")
            .build()
        val expectedResponse = mockk<Response>()

        every { chain.request() } returns request
        every { chain.proceed(request) } returns expectedResponse

        val response = interceptor.intercept(chain)

        assertEquals(expectedResponse, response)
        verify(exactly = 1) { chain.proceed(request) }
    }

    @Test
    fun `intercept passes through unhandled endpoints to chain proceed`() {
        val chain = mockk<Interceptor.Chain>()
        val request = Request.Builder()
            .url("https://example.com/api/v1/unhandled/")
            .build()

        val expectedResponse = mockk<Response>()

        every { chain.request() } returns request
        every { chain.proceed(request) } returns expectedResponse

        val response = interceptor.intercept(chain)

        assertEquals(expectedResponse, response)
        verify(exactly = 1) { chain.proceed(request) }
    }
}
