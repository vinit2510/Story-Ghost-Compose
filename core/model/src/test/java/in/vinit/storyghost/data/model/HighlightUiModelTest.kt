package `in`.vinit.storyghost.data.model

import org.junit.Assert.assertEquals
import org.junit.Test

class HighlightUiModelTest {

    @Test
    fun `toUiModel maps TrayItem with croppedImageVersion correctly`() {
        val item = HighlightsResponse.TrayItem(
            id = "highlight:123",
            title = "Vacation",
            mediaCount = 12,
            coverMedia = HighlightsResponse.TrayItem.CoverMedia(
                croppedImageVersion = HighlightsResponse.TrayItem.CoverMedia.ImageVersion(
                    url = "https://example.com/cropped.jpg"
                )
            )
        )

        val uiModel = item.toUiModel()

        assertEquals("highlight:123", uiModel.id)
        assertEquals("Vacation", uiModel.title)
        assertEquals("https://example.com/cropped.jpg", uiModel.coverUrl)
        assertEquals(12, uiModel.mediaCount)
    }

    @Test
    fun `toUiModel falls back to fullImageVersion when croppedImageVersion is null`() {
        val item = HighlightsResponse.TrayItem(
            id = "highlight:456",
            title = "Food",
            mediaCount = 5,
            coverMedia = HighlightsResponse.TrayItem.CoverMedia(
                croppedImageVersion = null,
                fullImageVersion = HighlightsResponse.TrayItem.CoverMedia.ImageVersion(
                    url = "https://example.com/full.jpg"
                )
            )
        )

        val uiModel = item.toUiModel()

        assertEquals("highlight:456", uiModel.id)
        assertEquals("https://example.com/full.jpg", uiModel.coverUrl)
    }

    @Test
    fun `toUiModel maps HighlightsResponse tray list correctly`() {
        val response = HighlightsResponse(
            tray = listOf(
                HighlightsResponse.TrayItem(id = "1", title = "H1", mediaCount = 2),
                HighlightsResponse.TrayItem(id = "2", title = "H2", mediaCount = 3)
            )
        )

        val list = response.toUiModel()

        assertEquals(2, list.size)
        assertEquals("H1", list[0].title)
        assertEquals("H2", list[1].title)
    }
}
