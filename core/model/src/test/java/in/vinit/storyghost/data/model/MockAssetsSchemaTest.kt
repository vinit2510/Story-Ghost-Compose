package `in`.vinit.storyghost.data.model

import com.google.gson.Gson
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class MockAssetsSchemaTest {

    private val gson = Gson()
    private val assetsDir = listOf(
        File("../../app/src/main/assets"),
        File("app/src/main/assets")
    ).first { it.isDirectory }

    private fun readAsset(name: String): String = File(assetsDir, name).readText()

    @Test
    fun `mock_following json deserializes into FollowingResponse and maps active users`() {
        val response = gson.fromJson(readAsset("mock_following.json"), FollowingResponse::class.java)
        assertEquals("ok", response.status)
        val activeUsers = response.toActiveStoryUsers()
        assertFalse(activeUsers.isEmpty())
        assertTrue(activeUsers.all { !it.id.isNullOrEmpty() && !it.username.isNullOrEmpty() })
    }

    @Test
    fun `mock_highlights json deserializes into HighlightsResponse and maps ui models`() {
        val response = gson.fromJson(readAsset("mock_highlights.json"), HighlightsResponse::class.java)
        assertEquals("ok", response.status)
        val items = response.toUiModel()
        assertFalse(items.isEmpty())
        assertTrue(items.all { it.id.isNotEmpty() && it.coverUrl.isNotEmpty() })
    }

    @Test
    fun `mock_search_user json deserializes into SearchUserResponse and maps story users`() {
        val response = gson.fromJson(readAsset("mock_search_user.json"), SearchUserResponse::class.java)
        assertEquals("ok", response.status)
        val users = response.toStoryUsers()
        assertFalse(users.isEmpty())
        assertTrue(users.all { !it.id.isNullOrEmpty() && !it.username.isNullOrEmpty() })
    }

    @Test
    fun `mock_user_info json deserializes into UserInfoResponse and maps profile ui model`() {
        val response = gson.fromJson(readAsset("mock_user_info.json"), UserInfoResponse::class.java)
        assertEquals("ok", response.status)
        assertNotNull(response.user)
        val profile = response.toUiModel()
        assertTrue(profile.id.isNotEmpty() && profile.username.isNotEmpty())
    }

    @Test
    fun `mock_user_story json deserializes into UserStoryResponse and maps story ui model`() {
        val response = gson.fromJson(readAsset("mock_user_story.json"), UserStoryResponse::class.java)
        assertEquals("ok", response.status)
        val reel = response.toUiModel()
        assertTrue(reel.id.isNotEmpty())
        assertFalse(reel.items.isEmpty())
        assertTrue(reel.items.all { it.mediaUrl.isNotEmpty() })
        assertTrue(reel.items.any { it.mentions.isNotEmpty() })
    }

    @Test
    fun `mock_user_highlights json deserializes into UserStoryResponse and maps highlight ui model`() {
        val response = gson.fromJson(readAsset("mock_user_highlights.json"), UserStoryResponse::class.java)
        assertEquals("ok", response.status)
        val reel = response.toUiModel()
        assertTrue(reel.id.startsWith("highlight:"))
        assertFalse(reel.items.isEmpty())
        assertTrue(reel.items.all { it.mediaUrl.isNotEmpty() })
    }
}
