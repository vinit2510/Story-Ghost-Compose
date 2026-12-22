package `in`.vinit.storyghost.data.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class StoryUiModelTest {

    @Test
    fun `toUiModel maps photo item with candidates correctly`() {
        val item = UserStoryResponse.ReelsMedia.Item(
            id = "photo_123",
            pk = "photo_123",
            mediaType = 1,
            takenAt = 1700000000L,
            imageVersions2 = UserStoryResponse.ImageVersions(
                candidates = listOf(
                    UserStoryResponse.ImageVersions.Candidate(url = "https://example.com/photo.jpg")
                )
            )
        )

        val uiModel = item.toUiModel()

        assertEquals("photo_123", uiModel.id)
        assertFalse(uiModel.isVideo)
        assertEquals("https://example.com/photo.jpg", uiModel.mediaUrl)
        assertEquals(1700000000L, uiModel.takenAt)
        assertTrue(uiModel.mentions.isEmpty())
    }

    @Test
    fun `toUiModel maps video item with videoVersions correctly`() {
        val item = UserStoryResponse.ReelsMedia.Item(
            id = "video_456",
            pk = "video_456",
            mediaType = 2,
            takenAt = 1700000001L,
            videoVersions = listOf(
                UserStoryResponse.VideoVersion(url = "https://example.com/video.mp4")
            )
        )

        val uiModel = item.toUiModel()

        assertEquals("video_456", uiModel.id)
        assertTrue(uiModel.isVideo)
        assertEquals("https://example.com/video.mp4", uiModel.mediaUrl)
        assertEquals(1700000001L, uiModel.takenAt)
    }

    @Test
    fun `toUiModel maps native reel_mentions correctly`() {
        val item = UserStoryResponse.ReelsMedia.Item(
            id = "item_with_mentions",
            mediaType = 1,
            reelMentions = listOf(
                UserStoryResponse.ReelMention(
                    x = 0.5,
                    y = 0.8,
                    user = UserStoryResponse.User(
                        username = "tagged_user",
                        fullName = "Tagged User"
                    )
                )
            )
        )

        val uiModel = item.toUiModel()

        assertEquals(1, uiModel.mentions.size)
        val mention = uiModel.mentions[0]
        assertEquals("tagged_user", mention.username)
        assertEquals("Tagged User", mention.fullName)
        assertEquals(0.5, mention.x, 0.001)
        assertEquals(0.8, mention.y, 0.001)
    }

    @Test
    fun `toUiModel maps ReelsMedia user to StoryUser correctly`() {
        val reel = UserStoryResponse.ReelsMedia(
            id = "reel_101",
            user = UserStoryResponse.User(
                id = "user_101",
                username = "creator",
                profilePicUrl = "https://example.com/pfp.jpg",
                isVerified = true
            ),
            items = listOf(
                UserStoryResponse.ReelsMedia.Item(id = "item_1")
            )
        )

        val uiModel = reel.toUiModel()

        assertEquals("reel_101", uiModel.id)
        assertEquals("user_101", uiModel.user.id)
        assertEquals("creator", uiModel.user.username)
        assertEquals("https://example.com/pfp.jpg", uiModel.user.profilePicUrl)
        assertTrue(uiModel.user.isVerified)
        assertEquals(1, uiModel.items.size)
    }
}
