package `in`.vinit.storyghost.data.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UserProfileUiModelTest {

    @Test
    fun `toUiModel maps UserInfoResponse correctly`() {
        val response = UserInfoResponse(
            user = UserInfoResponse.User(
                id = "user_42",
                username = "space_traveler",
                fullName = "Arthur Dent",
                profilePicUrl = "https://example.com/pfp.jpg",
                isVerified = true
            )
        )

        val uiModel = response.toUiModel()

        assertEquals("user_42", uiModel.id)
        assertEquals("space_traveler", uiModel.username)
        assertEquals("Arthur Dent", uiModel.fullName)
        assertEquals("https://example.com/pfp.jpg", uiModel.profilePicUrl)
        assertTrue(uiModel.isVerified)
    }

    @Test
    fun `toUiModel handles null user safely with defaults`() {
        val response = UserInfoResponse(user = null)

        val uiModel = response.toUiModel()

        assertEquals("", uiModel.id)
        assertEquals("", uiModel.username)
        assertEquals("", uiModel.fullName)
        assertEquals("", uiModel.profilePicUrl)
    }
}
