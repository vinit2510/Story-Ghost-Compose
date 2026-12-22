package `in`.vinit.storyghost.data.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class FollowingAndSearchMapperTest {

    @Test
    fun `toActiveStoryUsers filters out users without latest_reel_media`() {
        val response = FollowingResponse(
            users = listOf(
                FollowingResponse.User(
                    id = "1",
                    username = "active_user",
                    profilePicUrl = "https://example.com/1.jpg",
                    latestReelMedia = 1700000000L,
                    isVerified = true
                ),
                FollowingResponse.User(
                    id = "2",
                    username = "inactive_user",
                    latestReelMedia = 0L
                ),
                FollowingResponse.User(
                    id = "3",
                    username = "null_reel_user",
                    latestReelMedia = null
                )
            )
        )

        val active = response.toActiveStoryUsers()

        assertEquals(1, active.size)
        assertEquals("1", active[0].id)
        assertEquals("active_user", active[0].username)
        assertEquals("https://example.com/1.jpg", active[0].profilePicUrl)
        assertTrue(active[0].isVerified)
    }

    @Test
    fun `toStoryUsers maps SearchUserResponse correctly`() {
        val response = SearchUserResponse(
            list = listOf(
                SearchUserResponse.Data(
                    user = SearchUserResponse.Data.User(
                        id = "search_1",
                        username = "found_user",
                        profilePicUrl = "https://example.com/search.jpg",
                        isVerified = true
                    )
                ),
                SearchUserResponse.Data(user = null)
            )
        )

        val users = response.toStoryUsers()

        assertEquals(1, users.size)
        assertEquals("search_1", users[0].id)
        assertEquals("found_user", users[0].username)
        assertEquals("https://example.com/search.jpg", users[0].profilePicUrl)
        assertTrue(users[0].isVerified)
    }
}
