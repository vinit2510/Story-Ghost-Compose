package `in`.vinit.storyghost.data.model

import androidx.compose.runtime.Immutable
import com.google.gson.annotations.SerializedName

/**
 * Direct mapping of the Instagram Highlights Tray API response (`api/v1/highlights/{userId}/highlights_tray/`).
 *
 * Unused fields are marked `@Transient` and grouped at the bottom so Gson skips deserializing
 * them while keeping the schema documented for contributors. Move a field above and remove
 * `@Transient` (after verifying its live JSON type) before using it.
 */
@Immutable
data class HighlightsResponse(
    @SerializedName("status") val status: String? = null,
    @SerializedName("tray") val tray: List<TrayItem>? = null,
    @Transient @SerializedName("cursor") val cursor: Any? = null,
    @Transient @SerializedName("has_fetched_all_remaining_highlights") val hasFetchedAllRemainingHighlights: Any? = null,
    @Transient @SerializedName("highlights_tray_type") val highlightsTrayType: String? = null,
    @Transient @SerializedName("last_paginated_highlights_node_edited_at_ts") val lastPaginatedHighlightsNodeEditedAtTs: Any? = null,
    @Transient @SerializedName("suggested_highlights") val suggestedHighlights: Map<String, Any>? = null
) {

    @Immutable
    data class TrayItem(
        @SerializedName("cover_media") val coverMedia: CoverMedia? = null,
        @SerializedName("id") val id: String? = null,
        @SerializedName("media_count") val mediaCount: Int? = null,
        @SerializedName("title") val title: String? = null,
        @Transient @SerializedName("can_gif_quick_reply") val canGifQuickReply: Boolean? = null,
        @Transient @SerializedName("can_react_with_avatar") val canReactWithAvatar: Boolean? = null,
        @Transient @SerializedName("can_reply") val canReply: Boolean? = null,
        @Transient @SerializedName("can_reshare") val canReshare: Boolean? = null,
        @Transient @SerializedName("contains_stitched_media_blocked_by_rm") val containsStitchedMediaBlockedByRm: Boolean? = null,
        @Transient @SerializedName("contains_unavailable_story") val containsUnavailableStory: Boolean? = null,
        @Transient @SerializedName("created_at") val createdAt: Long? = null,
        @Transient @SerializedName("fan_club_stories_teaser_background_url") val fanClubStoriesTeaserBackgroundUrl: String? = null,
        @Transient @SerializedName("fan_club_stories_teaser_type") val fanClubStoriesTeaserType: String? = null,
        @Transient @SerializedName("highlight_pog_unseen") val highlightPogUnseen: Any? = null,
        @Transient @SerializedName("highlight_reel_type") val highlightReelType: String? = null,
        @Transient @SerializedName("is_archived") val isArchived: Boolean? = null,
        @Transient @SerializedName("is_converted_to_clips") val isConvertedToClips: Boolean? = null,
        @Transient @SerializedName("is_nux") val isNux: Boolean? = null,
        @Transient @SerializedName("is_pinned_highlight") val isPinnedHighlight: Boolean? = null,
        @Transient @SerializedName("latest_reel_media") val latestReelMedia: Long? = null,
        @Transient @SerializedName("prefetch_count") val prefetchCount: Int? = null,
        @Transient @SerializedName("ranked_position") val rankedPosition: Long? = null,
        @Transient @SerializedName("reel_type") val reelType: String? = null,
        @Transient @SerializedName("seen") val seen: Any? = null,
        @Transient @SerializedName("seen_ranked_position") val seenRankedPosition: Long? = null,
        @Transient @SerializedName("show_fan_club_stories_teaser") val showFanClubStoriesTeaser: Boolean? = null,
        @Transient @SerializedName("strong_id__") val strongId: String? = null,
        @Transient @SerializedName("updated_timestamp") val updatedTimestamp: Long? = null,
        @Transient @SerializedName("user") val user: User? = null
    ) {

        @Immutable
        data class CoverMedia(
            @SerializedName("cropped_image_version") val croppedImageVersion: ImageVersion? = null,
            @SerializedName("full_image_version") val fullImageVersion: ImageVersion? = null,
            @Transient @SerializedName("crop_rect") val cropRect: List<Double>? = null,
            @Transient @SerializedName("media_id") val mediaId: String? = null,
            @Transient @SerializedName("upload_id") val uploadId: Any? = null
        ) {

            @Immutable
            data class ImageVersion(
                @SerializedName("url") val url: String? = null,
                @Transient @SerializedName("height") val height: Int? = null,
                @Transient @SerializedName("scans_profile") val scansProfile: String? = null,
                @Transient @SerializedName("width") val width: Int? = null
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
