package `in`.vinit.storyghost.data.model

import androidx.compose.runtime.Immutable
import com.google.gson.annotations.SerializedName

/**
 * Direct mapping of the Instagram Highlights Tray API response (`api/v1/highlights/{userId}/highlights_tray/`).
 */
@Immutable
data class HighlightsResponse(
    @SerializedName("cursor") val cursor: Any? = null,
    @SerializedName("has_fetched_all_remaining_highlights") val hasFetchedAllRemainingHighlights: Any? = null,
    @SerializedName("highlights_tray_type") val highlightsTrayType: String? = null,
    @SerializedName("last_paginated_highlights_node_edited_at_ts") val lastPaginatedHighlightsNodeEditedAtTs: Any? = null,
    @SerializedName("status") val status: String? = null,
    @SerializedName("suggested_highlights") val suggestedHighlights: Map<String, Any>? = null,
    @SerializedName("tray") val tray: List<TrayItem>? = null
) {

    @Immutable
    data class TrayItem(
        @SerializedName("can_gif_quick_reply") val canGifQuickReply: Boolean? = null,
        @SerializedName("can_react_with_avatar") val canReactWithAvatar: Boolean? = null,
        @SerializedName("can_reply") val canReply: Boolean? = null,
        @SerializedName("can_reshare") val canReshare: Boolean? = null,
        @SerializedName("contains_stitched_media_blocked_by_rm") val containsStitchedMediaBlockedByRm: Boolean? = null,
        @SerializedName("contains_unavailable_story") val containsUnavailableStory: Boolean? = null,
        @SerializedName("cover_media") val coverMedia: CoverMedia? = null,
        @SerializedName("created_at") val createdAt: Long? = null,
        @SerializedName("fan_club_stories_teaser_background_url") val fanClubStoriesTeaserBackgroundUrl: String? = null,
        @SerializedName("fan_club_stories_teaser_type") val fanClubStoriesTeaserType: String? = null,
        @SerializedName("highlight_pog_unseen") val highlightPogUnseen: Any? = null,
        @SerializedName("highlight_reel_type") val highlightReelType: String? = null,
        @SerializedName("id") val id: String? = null,
        @SerializedName("is_archived") val isArchived: Boolean? = null,
        @SerializedName("is_converted_to_clips") val isConvertedToClips: Boolean? = null,
        @SerializedName("is_nux") val isNux: Boolean? = null,
        @SerializedName("is_pinned_highlight") val isPinnedHighlight: Boolean? = null,
        @SerializedName("latest_reel_media") val latestReelMedia: Long? = null,
        @SerializedName("media_count") val mediaCount: Int? = null,
        @SerializedName("prefetch_count") val prefetchCount: Int? = null,
        @SerializedName("ranked_position") val rankedPosition: Long? = null,
        @SerializedName("reel_type") val reelType: String? = null,
        @SerializedName("seen") val seen: Any? = null,
        @SerializedName("seen_ranked_position") val seenRankedPosition: Long? = null,
        @SerializedName("show_fan_club_stories_teaser") val showFanClubStoriesTeaser: Boolean? = null,
        @SerializedName("strong_id__") val strongId: String? = null,
        @SerializedName("title") val title: String? = null,
        @SerializedName("updated_timestamp") val updatedTimestamp: Long? = null,
        @SerializedName("user") val user: User? = null
    ) {

        @Immutable
        data class CoverMedia(
            @SerializedName("crop_rect") val cropRect: List<Double>? = null,
            @SerializedName("cropped_image_version") val croppedImageVersion: ImageVersion? = null,
            @SerializedName("full_image_version") val fullImageVersion: ImageVersion? = null,
            @SerializedName("media_id") val mediaId: String? = null,
            @SerializedName("upload_id") val uploadId: Any? = null
        ) {

            @Immutable
            data class ImageVersion(
                @SerializedName("height") val height: Int? = null,
                @SerializedName("scans_profile") val scansProfile: String? = null,
                @SerializedName("url") val url: String? = null,
                @SerializedName("width") val width: Int? = null
            )
        }

        @Immutable
        data class User(
            @SerializedName("account_badges") val accountBadges: List<Any>? = null,
            @SerializedName("full_name") val fullName: String? = null,
            @SerializedName("id") val id: String? = null,
            @SerializedName("interop_messaging_user_fbid") val interopMessagingUserFbid: Long? = null,
            @SerializedName("is_creator_agent_enabled") val isCreatorAgentEnabled: Boolean? = null,
            @SerializedName("is_private") val isPrivate: Boolean? = null,
            @SerializedName("is_verified") val isVerified: Boolean? = null,
            @SerializedName("pk") val pk: Long? = null,
            @SerializedName("pk_id") val pkId: String? = null,
            @SerializedName("profile_pic_id") val profilePicId: String? = null,
            @SerializedName("profile_pic_url") val profilePicUrl: String? = null,
            @SerializedName("strong_id__") val strongId: String? = null,
            @SerializedName("username") val username: String? = null
        )
    }
}
