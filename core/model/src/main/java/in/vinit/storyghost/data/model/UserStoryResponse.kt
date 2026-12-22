package `in`.vinit.storyghost.data.model

import androidx.compose.runtime.Immutable
import com.google.gson.annotations.SerializedName

/**
 * Direct mapping of the Instagram Reels Media API response (`api/v1/feed/reels_media/?reel_ids={reel_ids}`).
 */
@Immutable
data class UserStoryResponse(
    @SerializedName("reels_media") val reelsMedia: List<ReelsMedia>? = null,
    @SerializedName("reels") val reels: Map<String, ReelsMedia>? = null,
    @SerializedName("status") val status: String? = null
) {
    /**
     * Resolves the list of [ReelsMedia] whether returned in [reelsMedia] array or [reels] map.
     */
    val allReelsMedia: List<ReelsMedia>
        get() = reelsMedia ?: reels?.values?.toList() ?: emptyList()

    @Immutable
    data class ReelsMedia(
        @SerializedName("id") val id: String? = null,
        @SerializedName("reel_type") val reelType: String? = null,
        @SerializedName("user") val user: User? = null,
        @SerializedName("items") val items: List<Item>? = null,
        @SerializedName("latest_reel_media") val latestReelMedia: Long? = null,
        @SerializedName("seen") val seen: Long? = null,
        @SerializedName("can_reshare") val canReshare: Boolean? = null
    ) {
        @Immutable
        data class Item(
            @SerializedName("id") val id: String? = null,
            @SerializedName("pk") val pk: String? = null,
            @SerializedName("media_type") val mediaType: Int? = null,
            @SerializedName("original_width") val originalWidth: Int? = null,
            @SerializedName("original_height") val originalHeight: Int? = null,
            @SerializedName("taken_at") val takenAt: Long? = null,
            @SerializedName("expiring_at") val expiringAt: Long? = null,
            @SerializedName("user") val user: ItemUser? = null,
            @SerializedName("image_versions2") val imageVersions2: ImageVersions? = null,
            @SerializedName("video_versions") val videoVersions: List<VideoVersion>? = null,
            @SerializedName("story_bloks_stickers") val storyBloksStickers: List<StoryBloksSticker>? = null,
            @SerializedName("reel_mentions") val reelMentions: List<ReelMention>? = null
        ) {
            /**
             * Resolves mentions from native [reelMentions] or legacy fallback [storyBloksStickers].
             */
            val allMentions: List<StoryMention>
                get() {
                    val fromNative = reelMentions?.mapNotNull { mention ->
                        val username = mention.user?.username
                        if (!username.isNullOrEmpty()) {
                            StoryMention(
                                username = username,
                                fullName = mention.user.fullName.orEmpty(),
                                x = mention.x,
                                y = mention.y
                            )
                        } else null
                    }
                    if (!fromNative.isNullOrEmpty()) return fromNative

                    return storyBloksStickers?.mapNotNull { sticker ->
                        val igMention = sticker.bloksSticker?.stickerData?.igMention
                        val username = igMention?.username
                        if (!username.isNullOrEmpty()) {
                            StoryMention(
                                username = username,
                                fullName = igMention.fullName.orEmpty(),
                                x = sticker.x,
                                y = sticker.y
                            )
                        } else null
                    }.orEmpty()
                }

            @Immutable
            data class ItemUser(
                @SerializedName("id") val id: String? = null,
                @SerializedName("pk") val pk: String? = null,
                @SerializedName("is_ai_user") val isAiUser: Boolean? = null,
                @SerializedName("instagram_pk") val instagramPk: String? = null,
                @SerializedName("interop_messaging_user_fbid") val interopMessagingUserFbid: String? = null
            )
        }
    }

    @Immutable
    data class User(
        @SerializedName("id") val id: String? = null,
        @SerializedName("pk") val pk: String? = null,
        @SerializedName("username") val username: String? = null,
        @SerializedName("full_name") val fullName: String? = null,
        @SerializedName("profile_pic_url") val profilePicUrl: String? = null,
        @SerializedName("is_verified") val isVerified: Boolean? = null,
        @SerializedName("is_private") val isPrivate: Boolean? = null
    )

    @Immutable
    data class ImageVersions(
        @SerializedName("candidates") val candidates: List<Candidate>? = null
    ) {
        @Immutable
        data class Candidate(
            @SerializedName("url") val url: String? = null,
            @SerializedName("width") val width: Int? = null,
            @SerializedName("height") val height: Int? = null
        )
    }

    @Immutable
    data class VideoVersion(
        @SerializedName("url") val url: String? = null,
        @SerializedName("type") val type: Int? = null
    )

    @Immutable
    data class StoryMention(
        val username: String,
        val fullName: String = "",
        val x: Double = 0.0,
        val y: Double = 0.0
    )

    @Immutable
    data class ReelMention(
        @SerializedName("x") val x: Double = 0.0,
        @SerializedName("y") val y: Double = 0.0,
        @SerializedName("width") val width: Double = 0.0,
        @SerializedName("height") val height: Double = 0.0,
        @SerializedName("rotation") val rotation: Double = 0.0,
        @SerializedName("user") val user: User? = null
    )

    @Immutable
    data class StoryBloksSticker(
        @SerializedName("x") val x: Double = 0.0,
        @SerializedName("y") val y: Double = 0.0,
        @SerializedName("width") val width: Double = 0.0,
        @SerializedName("height") val height: Double = 0.0,
        @SerializedName("bloks_sticker") val bloksSticker: BloksSticker? = null
    ) {
        @Immutable
        data class BloksSticker(
            @SerializedName("sticker_data") val stickerData: StickerData? = null
        ) {
            @Immutable
            data class StickerData(
                @SerializedName("ig_mention") val igMention: IgMention? = null
            ) {
                @Immutable
                data class IgMention(
                    @SerializedName("username") val username: String? = null,
                    @SerializedName("full_name") val fullName: String? = null
                )
            }
        }
    }
}
