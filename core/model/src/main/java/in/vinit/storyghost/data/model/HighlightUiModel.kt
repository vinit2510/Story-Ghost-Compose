package `in`.vinit.storyghost.data.model

import androidx.compose.runtime.Immutable

/**
 * UI layer model representing a highlight reel item in the highlights grid.
 *
 * Decouples the UI layer from the [HighlightsResponse] network DTO.
 */
@Immutable
data class HighlightItemUiModel(
    val id: String = "",
    val title: String = "",
    val coverUrl: String = "",
    val mediaCount: Int = 0
)

/**
 * Maps [HighlightsResponse.TrayItem] DTO to clean [HighlightItemUiModel].
 */
fun HighlightsResponse.TrayItem.toUiModel(): HighlightItemUiModel {
    val coverUrl = coverMedia?.croppedImageVersion?.url
        ?: coverMedia?.fullImageVersion?.url
        ?: ""
    return HighlightItemUiModel(
        id = id.orEmpty(),
        title = title.orEmpty(),
        coverUrl = coverUrl,
        mediaCount = mediaCount ?: 0
    )
}

/**
 * Maps [HighlightsResponse] DTO to a list of [HighlightItemUiModel].
 */
fun HighlightsResponse.toUiModel(): List<HighlightItemUiModel> {
    return tray?.map { it.toUiModel() }.orEmpty()
}
