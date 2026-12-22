package `in`.vinit.storyghost.data.model

import androidx.compose.runtime.Immutable

/**
 * UI layer models representing a story or highlight reel ready for rendering in Compose.
 *
 * This decouples the UI layer (Screens, ViewModels, Composables) from volatile network DTO schemas,
 * ensuring backend/API changes only require updating the mapper rather than touching UI code.
 */
@Immutable
data class StoryReelUiModel(
    val id: String = "",
    val user: StoryUser = StoryUser(),
    val items: List<StoryMediaUiModel> = emptyList()
)

@Immutable
data class StoryMediaUiModel(
    val id: String = "",
    val isVideo: Boolean = false,
    val mediaUrl: String = "",
    val takenAt: Long? = null,
    val mentions: List<StoryMentionUiModel> = emptyList()
)

@Immutable
data class StoryMentionUiModel(
    val username: String = "",
    val fullName: String = "",
    val x: Double = 0.0,
    val y: Double = 0.0
)

/**
 * Maps [UserStoryResponse.ReelsMedia] DTO to clean [StoryReelUiModel].
 */
fun UserStoryResponse.ReelsMedia.toUiModel(): StoryReelUiModel {
    val mappedUser = user?.let {
        StoryUser(
            id = it.id ?: it.pk,
            username = it.username,
            profilePicUrl = it.profilePicUrl,
            isVerified = it.isVerified ?: false
        )
    } ?: StoryUser()

    val mappedItems = items?.map { it.toUiModel() } ?: emptyList()

    return StoryReelUiModel(
        id = id ?: "",
        user = mappedUser,
        items = mappedItems
    )
}

/**
 * Maps [UserStoryResponse.ReelsMedia.Item] DTO to clean [StoryMediaUiModel].
 */
fun UserStoryResponse.ReelsMedia.Item.toUiModel(): StoryMediaUiModel {
    val isVideo = mediaType == 2
    val resolvedUrl = if (isVideo) {
        videoVersions?.firstOrNull()?.url.orEmpty()
    } else {
        imageVersions2?.candidates?.firstOrNull()?.url.orEmpty()
    }

    val resolvedMentions = allMentions.map { mention ->
        StoryMentionUiModel(
            username = mention.username,
            fullName = mention.fullName,
            x = mention.x,
            y = mention.y
        )
    }

    return StoryMediaUiModel(
        id = id ?: pk ?: "",
        isVideo = isVideo,
        mediaUrl = resolvedUrl,
        takenAt = takenAt,
        mentions = resolvedMentions
    )
}

/**
 * Maps [UserStoryResponse] DTO to [StoryReelUiModel] resolving the first reel.
 */
fun UserStoryResponse.toUiModel(): StoryReelUiModel {
    return allReelsMedia.firstOrNull()?.toUiModel() ?: StoryReelUiModel()
}
