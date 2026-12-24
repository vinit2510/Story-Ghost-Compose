package `in`.vinit.storyghost.data.model

import androidx.compose.runtime.Immutable
import com.google.gson.annotations.SerializedName

/**
 * Direct mapping of the Instagram Reels Media API response (`api/v1/feed/reels_media/?reel_ids={reel_ids}`).
 *
 * Unused fields are marked `@Transient` and grouped at the bottom so Gson skips deserializing
 * them while keeping the schema documented for contributors. Move a field above and remove
 * `@Transient` (after verifying its live JSON type) before using it.
 */
@Immutable
data class UserStoryResponse(
    @SerializedName("reels") val reels: Map<String, ReelsMedia>? = null,
    @SerializedName("should_pin_ai_content_label") val shouldPinAiContentLabel: Boolean? = null,
    @SerializedName("status") val status: String? = null
) {

    @Immutable
    data class ReelsMedia(
        @SerializedName("id") val id: String? = null,
        @SerializedName("items") val items: List<Item>? = null,
        @SerializedName("title") val title: String? = null,
        @SerializedName("user") val user: User? = null,
        @Transient @SerializedName("ad_expiry_timestamp_in_millis") val adExpiryTimestampInMillis: Any? = null,
        @Transient @SerializedName("can_gif_quick_reply") val canGifQuickReply: Boolean? = null,
        @Transient @SerializedName("can_react_with_avatar") val canReactWithAvatar: Boolean? = null,
        @Transient @SerializedName("can_reply") val canReply: Boolean? = null,
        @Transient @SerializedName("can_reshare") val canReshare: Boolean? = null,
        @Transient @SerializedName("cover_media") val coverMedia: CoverMedia? = null,
        @Transient @SerializedName("created_at") val createdAt: Long? = null,
        @Transient @SerializedName("disabled_reply_types") val disabledReplyTypes: List<String>? = null,
        @Transient @SerializedName("expiring_at") val expiringAt: Long? = null,
        @Transient @SerializedName("highlight_reel_type") val highlightReelType: String? = null,
        @Transient @SerializedName("is_added_to_main_grid") val isAddedToMainGrid: Boolean? = null,
        @Transient @SerializedName("is_archived") val isArchived: Boolean? = null,
        @Transient @SerializedName("is_cacheable") val isCacheable: Boolean? = null,
        @Transient @SerializedName("is_converted_to_clips") val isConvertedToClips: Boolean? = null,
        @Transient @SerializedName("is_cta_sticker_available") val isCtaStickerAvailable: Any? = null,
        @Transient @SerializedName("is_nux") val isNux: Boolean? = null,
        @Transient @SerializedName("is_pinned_highlight") val isPinnedHighlight: Boolean? = null,
        @Transient @SerializedName("latest_reel_media") val latestReelMedia: Long? = null,
        @Transient @SerializedName("media_count") val mediaCount: Int? = null,
        @Transient @SerializedName("media_ids") val mediaIds: List<Long>? = null,
        @Transient @SerializedName("pool_refresh_ttl_in_sec") val poolRefreshTtlInSec: Any? = null,
        @Transient @SerializedName("prefetch_count") val prefetchCount: Int? = null,
        @Transient @SerializedName("reel_type") val reelType: String? = null,
        @Transient @SerializedName("seen") val seen: Long? = null,
        @Transient @SerializedName("should_treat_link_sticker_as_cta") val shouldTreatLinkStickerAsCta: Any? = null,
        @Transient @SerializedName("show_expiration_tray_signal") val showExpirationTraySignal: Boolean? = null,
        @Transient @SerializedName("story_digest_info") val storyDigestInfo: Any? = null,
        @Transient @SerializedName("strong_id__") val strongId: String? = null
    ) {

        @Immutable
        data class CoverMedia(
            @SerializedName("crop_rect") val cropRect: List<Double>? = null,
            @SerializedName("cropped_image_version") val croppedImageVersion: CoverImageVersion? = null,
            @SerializedName("full_image_version") val fullImageVersion: Any? = null,
            @SerializedName("media_id") val mediaId: String? = null,
            @SerializedName("upload_id") val uploadId: Any? = null
        ) {

            @Immutable
            data class CoverImageVersion(
                @SerializedName("height") val height: Int? = null,
                @SerializedName("scans_profile") val scansProfile: String? = null,
                @SerializedName("url") val url: String? = null,
                @SerializedName("width") val width: Int? = null
            )
        }

        @Immutable
        data class Item(
            @SerializedName("id") val id: String? = null,
            @SerializedName("image_versions2") val imageVersions2: ImageVersions? = null,
            @SerializedName("media_type") val mediaType: Int? = null,
            @SerializedName("pk") val pk: Long? = null,
            @SerializedName("reel_mentions") val reelMentions: List<ReelMention>? = null,
            @SerializedName("taken_at") val takenAt: Long? = null,
            @SerializedName("video_versions") val videoVersions: List<VideoVersion>? = null,
            @Transient @SerializedName("ai_label_info") val aiLabelInfo: AiLabelInfo? = null,
            @Transient @SerializedName("archive_story_deletion_ts") val archiveStoryDeletionTs: Long? = null,
            @Transient @SerializedName("boost_unavailable_identifier") val boostUnavailableIdentifier: Any? = null,
            @Transient @SerializedName("boost_unavailable_reason") val boostUnavailableReason: Any? = null,
            @Transient @SerializedName("boost_unavailable_reason_v2") val boostUnavailableReasonV2: Any? = null,
            @Transient @SerializedName("can_extend_expiration") val canExtendExpiration: Any? = null,
            @Transient @SerializedName("can_hype") val canHype: Boolean? = null,
            @Transient @SerializedName("can_mention_back") val canMentionBack: Boolean? = null,
            @Transient @SerializedName("can_mention_share") val canMentionShare: Boolean? = null,
            @Transient @SerializedName("can_play_spotify_audio") val canPlaySpotifyAudio: Boolean? = null,
            @Transient @SerializedName("can_reply") val canReply: Boolean? = null,
            @Transient @SerializedName("can_reshare") val canReshare: Boolean? = null,
            @Transient @SerializedName("can_reshare_to_story") val canReshareToStory: Boolean? = null,
            @Transient @SerializedName("can_see_insights_as_brand") val canSeeInsightsAsBrand: Boolean? = null,
            @Transient @SerializedName("can_send_prompt") val canSendPrompt: Boolean? = null,
            @Transient @SerializedName("can_viewer_save") val canViewerSave: Boolean? = null,
            @Transient @SerializedName("caption") val caption: Any? = null,
            @Transient @SerializedName("caption_is_edited") val captionIsEdited: Boolean? = null,
            @Transient @SerializedName("client_cache_key") val clientCacheKey: String? = null,
            @Transient @SerializedName("coauthor_producers") val coauthorProducers: List<Any>? = null,
            @Transient @SerializedName("code") val code: String? = null,
            @Transient @SerializedName("commenting_disabled_for_viewer") val commentingDisabledForViewer: Boolean? = null,
            @Transient @SerializedName("create_mode_attribution") val createModeAttribution: CreateModeAttribution? = null,
            @Transient @SerializedName("creative_config") val creativeConfig: CreativeConfig? = null,
            @Transient @SerializedName("crosspost") val crosspost: List<String>? = null,
            @Transient @SerializedName("crosspost_metadata") val crosspostMetadata: CrosspostMetadata? = null,
            @Transient @SerializedName("cutout_sticker_info") val cutoutStickerInfo: List<Any>? = null,
            @Transient @SerializedName("deleted_reason") val deletedReason: Int? = null,
            @Transient @SerializedName("device_timestamp") val deviceTimestamp: Long? = null,
            @Transient @SerializedName("expiring_at") val expiringAt: Long? = null,
            @Transient @SerializedName("fbid") val fbid: Long? = null,
            @Transient @SerializedName("filter_type") val filterType: Int? = null,
            @Transient @SerializedName("fundraiser_tag") val fundraiserTag: FundraiserTag? = null,
            @Transient @SerializedName("gen_ai_detection_method") val genAiDetectionMethod: GenAiDetectionMethod? = null,
            @Transient @SerializedName("has_audio") val hasAudio: Boolean? = null,
            @Transient @SerializedName("has_high_risk_gen_ai_inform_treatment") val hasHighRiskGenAiInformTreatment: Boolean? = null,
            @Transient @SerializedName("has_liked") val hasLiked: Boolean? = null,
            @Transient @SerializedName("has_privately_liked") val hasPrivatelyLiked: Boolean? = null,
            @Transient @SerializedName("has_superliked") val hasSuperliked: Boolean? = null,
            @Transient @SerializedName("has_translation") val hasTranslation: Boolean? = null,
            @Transient @SerializedName("hide_view_all_comment_entrypoint") val hideViewAllCommentEntrypoint: Boolean? = null,
            @Transient @SerializedName("highlights_info") val highlightsInfo: HighlightsInfo? = null,
            @Transient @SerializedName("ig_media_sharing_disabled") val igMediaSharingDisabled: Boolean? = null,
            @Transient @SerializedName("integrity_review_decision") val integrityReviewDecision: String? = null,
            @Transient @SerializedName("is_affiliate_commission_eligible") val isAffiliateCommissionEligible: Boolean? = null,
            @Transient @SerializedName("is_arirang_prize") val isArirangPrize: Boolean? = null,
            @Transient @SerializedName("is_dash_eligible") val isDashEligible: Int? = null,
            @Transient @SerializedName("is_first_take") val isFirstTake: Boolean? = null,
            @Transient @SerializedName("is_from_ayt_clips_inspiration") val isFromAytClipsInspiration: Boolean? = null,
            @Transient @SerializedName("is_from_discovery_surface") val isFromDiscoverySurface: Boolean? = null,
            @Transient @SerializedName("is_music_collection_story") val isMusicCollectionStory: Boolean? = null,
            @Transient @SerializedName("is_music_collection_summary") val isMusicCollectionSummary: Boolean? = null,
            @Transient @SerializedName("is_open_to_public_submission") val isOpenToPublicSubmission: Boolean? = null,
            @Transient @SerializedName("is_organic_product_tagging_eligible") val isOrganicProductTaggingEligible: Boolean? = null,
            @Transient @SerializedName("is_paid_partnership") val isPaidPartnership: Boolean? = null,
            @Transient @SerializedName("is_photo_mash_story") val isPhotoMashStory: Boolean? = null,
            @Transient @SerializedName("is_quicksnap_recap") val isQuicksnapRecap: Boolean? = null,
            @Transient @SerializedName("is_reel_media") val isReelMedia: Boolean? = null,
            @Transient @SerializedName("is_reshare_of_text_post_app_media_in_ig") val isReshareOfTextPostAppMediaInIg: Boolean? = null,
            @Transient @SerializedName("is_rollcall_v2") val isRollcallV2: Boolean? = null,
            @Transient @SerializedName("is_story_edited") val isStoryEdited: Boolean? = null,
            @Transient @SerializedName("is_story_image_with_music") val isStoryImageWithMusic: Boolean? = null,
            @Transient @SerializedName("is_superlative") val isSuperlative: Boolean? = null,
            @Transient @SerializedName("is_tagged_media_shared_to_viewer_profile_grid") val isTaggedMediaSharedToViewerProfileGrid: Boolean? = null,
            @Transient @SerializedName("is_terminal_video_segment") val isTerminalVideoSegment: Boolean? = null,
            @Transient @SerializedName("is_viewer_mentioned") val isViewerMentioned: Boolean? = null,
            @Transient @SerializedName("is_visual_reply_commenter_notice_enabled") val isVisualReplyCommenterNoticeEnabled: Boolean? = null,
            @Transient @SerializedName("media_attributions_data") val mediaAttributionsData: List<Any>? = null,
            @Transient @SerializedName("media_overlay_info") val mediaOverlayInfo: Any? = null,
            @Transient @SerializedName("media_ui_attributions_data_v2") val mediaUiAttributionsDataV2: List<Any>? = null,
            @Transient @SerializedName("mezql_token") val mezqlToken: String? = null,
            @Transient @SerializedName("music_metadata") val musicMetadata: Any? = null,
            @Transient @SerializedName("number_of_qualities") val numberOfQualities: Int? = null,
            @Transient @SerializedName("organic_tracking_token") val organicTrackingToken: String? = null,
            @Transient @SerializedName("original_height") val originalHeight: Int? = null,
            @Transient @SerializedName("original_media_type") val originalMediaType: Int? = null,
            @Transient @SerializedName("original_width") val originalWidth: Int? = null,
            @Transient @SerializedName("product_type") val productType: String? = null,
            @Transient @SerializedName("query_cache_test_11") val queryCacheTest11: String? = null,
            @Transient @SerializedName("reshared_story_media_author") val resharedStoryMediaAuthor: User? = null,
            @Transient @SerializedName("segmented_video_group_id") val segmentedVideoGroupId: String? = null,
            @Transient @SerializedName("sharing_friction_info") val sharingFrictionInfo: SharingFrictionInfo? = null,
            @Transient @SerializedName("shop_routing_user_id") val shopRoutingUserId: Any? = null,
            @Transient @SerializedName("should_request_ads") val shouldRequestAds: Boolean? = null,
            @Transient @SerializedName("should_show_author_pog_for_tagged_media_shared_to_profile_grid") val shouldShowAuthorPogForTaggedMediaSharedToProfileGrid: Boolean? = null,
            @Transient @SerializedName("show_one_tap_fb_share_tooltip") val showOneTapFbShareTooltip: Boolean? = null,
            @Transient @SerializedName("source_type") val sourceType: Int? = null,
            @Transient @SerializedName("spatial_media_info") val spatialMediaInfo: Any? = null,
            @Transient @SerializedName("story_bloks_tappables") val storyBloksTappables: List<StoryBloksTappable>? = null,
            @Transient @SerializedName("story_collection_stickers") val storyCollectionStickers: List<Any>? = null,
            @Transient @SerializedName("story_comments") val storyComments: List<StoryComment>? = null,
            @Transient @SerializedName("story_critic_stickers") val storyCriticStickers: List<Any>? = null,
            @Transient @SerializedName("story_custom_like") val storyCustomLike: Any? = null,
            @Transient @SerializedName("story_feed_media") val storyFeedMedia: List<StoryFeedMedia>? = null,
            @Transient @SerializedName("story_highlight_reshare_stickers") val storyHighlightReshareStickers: List<Any>? = null,
            @Transient @SerializedName("story_link_stickers") val storyLinkStickers: List<StoryLinkSticker>? = null,
            @Transient @SerializedName("story_live_replay_stickers") val storyLiveReplayStickers: List<Any>? = null,
            @Transient @SerializedName("story_music_stickers") val storyMusicStickers: List<StoryMusicSticker>? = null,
            @Transient @SerializedName("story_sports_game_stickers") val storySportsGameStickers: List<Any>? = null,
            @Transient @SerializedName("strong_id__") val strongId: String? = null,
            @Transient @SerializedName("subscribe_cta_visible") val subscribeCtaVisible: Boolean? = null,
            @Transient @SerializedName("supports_reel_reactions") val supportsReelReactions: Boolean? = null,
            @Transient @SerializedName("trending_content_info") val trendingContentInfo: List<Any>? = null,
            @Transient @SerializedName("user") val user: ItemUser? = null,
            @Transient @SerializedName("video_codec") val videoCodec: String? = null,
            @Transient @SerializedName("video_dash_manifest") val videoDashManifest: String? = null,
            @Transient @SerializedName("video_duration") val videoDuration: Double? = null,
            @Transient @SerializedName("voice_replies_enabled") val voiceRepliesEnabled: Boolean? = null,
            @Transient @SerializedName("wearable_shared_media_resolutions") val wearableSharedMediaResolutions: List<Any>? = null,
            @Transient @SerializedName("wearables_creator_tools_info") val wearablesCreatorToolsInfo: List<Any>? = null
        ) {

            @Immutable
            data class StoryBloksTappable(
                @SerializedName("bloks_tappable_sticker") val bloksTappableSticker: BloksTappableSticker? = null,
                @SerializedName("custom_text_color") val customTextColor: Any? = null,
                @SerializedName("display_type") val displayType: String? = null,
                @SerializedName("end_time_ms") val endTimeMs: Long? = null,
                @SerializedName("height") val height: Double? = null,
                @SerializedName("id") val id: String? = null,
                @SerializedName("is_fb_sticker") val isFbSticker: Int? = null,
                @SerializedName("is_hidden") val isHidden: Int? = null,
                @SerializedName("is_pinned") val isPinned: Int? = null,
                @SerializedName("is_sticker") val isSticker: Int? = null,
                @SerializedName("rotation") val rotation: Double? = null,
                @SerializedName("start_time_ms") val startTimeMs: Long? = null,
                @SerializedName("width") val width: Double? = null,
                @SerializedName("x") val x: Double? = null,
                @SerializedName("y") val y: Double? = null,
                @SerializedName("z") val z: Int? = null
            ) {

                @Immutable
                data class BloksTappableSticker(
                    @SerializedName("accessibility_hint") val accessibilityHint: Any? = null,
                    @SerializedName("action_tooltip_text") val actionTooltipText: Any? = null,
                    @SerializedName("bloks_app") val bloksApp: String? = null,
                    @SerializedName("bloks_parameters") val bloksParameters: Map<String, Any>? = null,
                    @SerializedName("bloks_parameters_json") val bloksParametersJson: String? = null,
                    @SerializedName("id") val id: String? = null,
                    @SerializedName("nux_tooltip_text") val nuxTooltipText: String? = null,
                    @SerializedName("should_preload") val shouldPreload: Boolean? = null,
                    @SerializedName("show_tooltip_count") val showTooltipCount: Int? = null
                )
            }

            @Immutable
            data class StoryComment(
                @SerializedName("bit_flags") val bitFlags: Int? = null,
                @SerializedName("content_type") val contentType: String? = null,
                @SerializedName("created_at") val createdAt: Long? = null,
                @SerializedName("created_at_for_fb_app") val createdAtForFbApp: Long? = null,
                @SerializedName("created_at_utc") val createdAtUtc: Long? = null,
                @SerializedName("did_report_as_spam") val didReportAsSpam: Boolean? = null,
                @SerializedName("is_covered") val isCovered: Boolean? = null,
                @SerializedName("is_ranked_comment") val isRankedComment: Boolean? = null,
                @SerializedName("media_id") val mediaId: Long? = null,
                @SerializedName("pk") val pk: String? = null,
                @SerializedName("share_enabled") val shareEnabled: Boolean? = null,
                @SerializedName("status") val status: String? = null,
                @SerializedName("strong_id__") val strongId: String? = null,
                @SerializedName("text") val text: String? = null,
                @SerializedName("type") val type: Int? = null,
                @SerializedName("user") val user: User? = null,
                @SerializedName("user_id") val userId: Long? = null
            )

            @Immutable
            data class AiLabelInfo(
                @SerializedName("attribution_label_text") val attributionLabelText: String? = null,
                @SerializedName("can_edit_self_disclosure") val canEditSelfDisclosure: Boolean? = null,
                @SerializedName("content_sheet_sections") val contentSheetSections: List<Any>? = null,
                @SerializedName("gen_ai_detection_method") val genAiDetectionMethod: String? = null,
                @SerializedName("is_self_disclosed") val isSelfDisclosed: Boolean? = null,
                @SerializedName("should_read_attribution_label") val shouldReadAttributionLabel: Boolean? = null,
                @SerializedName("subtitle_text") val subtitleText: String? = null
            )

            @Immutable
            data class CreateModeAttribution(
                @SerializedName("name") val name: String? = null,
                @SerializedName("type") val type: String? = null
            )

            @Immutable
            data class CreativeConfig(
                @SerializedName("attribution_user") val attributionUser: Any? = null,
                @SerializedName("camera_facing") val cameraFacing: String? = null,
                @SerializedName("capture_type") val captureType: String? = null,
                @SerializedName("creation_tool_info") val creationToolInfo: Any? = null,
                @SerializedName("effect_configs") val effectConfigs: Any? = null,
                @SerializedName("effect_preview") val effectPreview: Any? = null,
                @SerializedName("face_effect_id") val faceEffectId: Any? = null,
                @SerializedName("failure_reason") val failureReason: Any? = null,
                @SerializedName("gen_ai_tool_info") val genAiToolInfo: Any? = null,
                @SerializedName("should_render_try_it_on") val shouldRenderTryItOn: Boolean? = null
            )

            @Immutable
            data class CrosspostMetadata(
                @SerializedName("fb_downstream_use_xpost_metadata") val fbDownstreamUseXpostMetadata: FbDownstreamUseXpostMetadata? = null
            ) {

                @Immutable
                data class FbDownstreamUseXpostMetadata(
                    @SerializedName("downstream_use_xpost_deny_reason") val downstreamUseXpostDenyReason: String? = null
                )
            }

            @Immutable
            data class FundraiserTag(
                @SerializedName("has_standalone_fundraiser") val hasStandaloneFundraiser: Boolean? = null
            )

            @Immutable
            data class GenAiDetectionMethod(
                @SerializedName("detection_method") val detectionMethod: String? = null
            )

            @Immutable
            data class HighlightsInfo(
                @SerializedName("added_to") val addedTo: List<AddedTo>? = null
            ) {

                @Immutable
                data class AddedTo(
                    @SerializedName("reel_id") val reelId: String? = null,
                    @SerializedName("title") val title: String? = null
                )
            }

            @Immutable
            data class SharingFrictionInfo(
                @SerializedName("bloks_app_url") val bloksAppUrl: Any? = null,
                @SerializedName("sharing_friction_payload") val sharingFrictionPayload: Any? = null,
                @SerializedName("should_have_sharing_friction") val shouldHaveSharingFriction: Boolean? = null
            )

            @Immutable
            data class StoryFeedMedia(
                @SerializedName("clips_creation_entry_point") val clipsCreationEntryPoint: String? = null,
                @SerializedName("custom_text_color") val customTextColor: Any? = null,
                @SerializedName("end_time_ms") val endTimeMs: Long? = null,
                @SerializedName("height") val height: Double? = null,
                @SerializedName("id") val id: String? = null,
                @SerializedName("is_fb_sticker") val isFbSticker: Int? = null,
                @SerializedName("is_hidden") val isHidden: Int? = null,
                @SerializedName("is_pinned") val isPinned: Int? = null,
                @SerializedName("is_sticker") val isSticker: Int? = null,
                @SerializedName("media_code") val mediaCode: String? = null,
                @SerializedName("media_compound_str") val mediaCompoundStr: String? = null,
                @SerializedName("media_id") val mediaId: String? = null,
                @SerializedName("media_type") val mediaType: String? = null,
                @SerializedName("product_type") val productType: String? = null,
                @SerializedName("rotation") val rotation: Double? = null,
                @SerializedName("start_time_ms") val startTimeMs: Long? = null,
                @SerializedName("uncapped_height_ratio") val uncappedHeightRatio: Double? = null,
                @SerializedName("uncapped_width_ratio") val uncappedWidthRatio: Double? = null,
                @SerializedName("width") val width: Double? = null,
                @SerializedName("x") val x: Double? = null,
                @SerializedName("y") val y: Double? = null,
                @SerializedName("z") val z: Int? = null
            )

            @Immutable
            data class StoryLinkSticker(
                @SerializedName("custom_text_color") val customTextColor: Any? = null,
                @SerializedName("end_time_ms") val endTimeMs: Long? = null,
                @SerializedName("height") val height: Double? = null,
                @SerializedName("id") val id: String? = null,
                @SerializedName("is_fb_sticker") val isFbSticker: Int? = null,
                @SerializedName("is_hidden") val isHidden: Int? = null,
                @SerializedName("is_pinned") val isPinned: Int? = null,
                @SerializedName("is_sticker") val isSticker: Int? = null,
                @SerializedName("rotation") val rotation: Double? = null,
                @SerializedName("start_time_ms") val startTimeMs: Long? = null,
                @SerializedName("story_link") val storyLink: StoryLink? = null,
                @SerializedName("width") val width: Double? = null,
                @SerializedName("x") val x: Double? = null,
                @SerializedName("y") val y: Double? = null,
                @SerializedName("z") val z: Int? = null
            ) {

                @Immutable
                data class StoryLink(
                    @SerializedName("click_id") val clickId: String? = null,
                    @SerializedName("display_url") val displayUrl: String? = null,
                    @SerializedName("link_title") val linkTitle: String? = null,
                    @SerializedName("link_type") val linkType: String? = null,
                    @SerializedName("story_link_id") val storyLinkId: String? = null,
                    @SerializedName("url") val url: String? = null
                )
            }

            @Immutable
            data class StoryMusicSticker(
                @SerializedName("attribution") val attribution: String? = null,
                @SerializedName("custom_text_color") val customTextColor: Any? = null,
                @SerializedName("display_type") val displayType: String? = null,
                @SerializedName("end_time_ms") val endTimeMs: Long? = null,
                @SerializedName("height") val height: Double? = null,
                @SerializedName("id") val id: String? = null,
                @SerializedName("is_fb_sticker") val isFbSticker: Int? = null,
                @SerializedName("is_hidden") val isHidden: Int? = null,
                @SerializedName("is_pinned") val isPinned: Int? = null,
                @SerializedName("is_sticker") val isSticker: Int? = null,
                @SerializedName("music_asset_info") val musicAssetInfo: MusicAssetInfo? = null,
                @SerializedName("original_sound_info") val originalSoundInfo: OriginalSoundInfo? = null,
                @SerializedName("rotation") val rotation: Double? = null,
                @SerializedName("start_time_ms") val startTimeMs: Long? = null,
                @SerializedName("width") val width: Double? = null,
                @SerializedName("x") val x: Double? = null,
                @SerializedName("y") val y: Double? = null,
                @SerializedName("z") val z: Int? = null
            ) {

                @Immutable
                data class MusicAssetInfo(
                    @SerializedName("allow_media_creation_with_music") val allowMediaCreationWithMusic: Boolean? = null,
                    @SerializedName("allows_saving") val allowsSaving: Boolean? = null,
                    @SerializedName("artist_id") val artistId: Any? = null,
                    @SerializedName("audio_asset_id") val audioAssetId: String? = null,
                    @SerializedName("audio_asset_start_time_in_ms") val audioAssetStartTimeInMs: Long? = null,
                    @SerializedName("audio_cluster_id") val audioClusterId: String? = null,
                    @SerializedName("audio_filter_infos") val audioFilterInfos: List<Any>? = null,
                    @SerializedName("audio_muting_info") val audioMutingInfo: AudioMutingInfo? = null,
                    @SerializedName("contains_lyrics") val containsLyrics: Any? = null,
                    @SerializedName("cover_artwork_thumbnail_uri") val coverArtworkThumbnailUri: String? = null,
                    @SerializedName("cover_artwork_uri") val coverArtworkUri: String? = null,
                    @SerializedName("dark_message") val darkMessage: Any? = null,
                    @SerializedName("dash_manifest") val dashManifest: String? = null,
                    @SerializedName("derived_content_id") val derivedContentId: Any? = null,
                    @SerializedName("derived_content_start_time_in_composition_in_ms") val derivedContentStartTimeInCompositionInMs: Any? = null,
                    @SerializedName("display_artist") val displayArtist: String? = null,
                    @SerializedName("display_labels") val displayLabels: Any? = null,
                    @SerializedName("duration_in_ms") val durationInMs: Long? = null,
                    @SerializedName("fast_start_progressive_download_url") val fastStartProgressiveDownloadUrl: String? = null,
                    @SerializedName("formatted_clips_media_count") val formattedClipsMediaCount: Any? = null,
                    @SerializedName("has_lyrics") val hasLyrics: Boolean? = null,
                    @SerializedName("highlight_start_times_in_ms") val highlightStartTimesInMs: List<Int>? = null,
                    @SerializedName("id") val id: String? = null,
                    @SerializedName("ig_artist") val igArtist: User? = null,
                    @SerializedName("ig_username") val igUsername: String? = null,
                    @SerializedName("is_bookmarked") val isBookmarked: Boolean? = null,
                    @SerializedName("is_eligible_for_audio_effects") val isEligibleForAudioEffects: Boolean? = null,
                    @SerializedName("is_eligible_for_vinyl_sticker") val isEligibleForVinylSticker: Boolean? = null,
                    @SerializedName("is_explicit") val isExplicit: Boolean? = null,
                    @SerializedName("is_trending_in_clips") val isTrendingInClips: Boolean? = null,
                    @SerializedName("licensed_music_subtype") val licensedMusicSubtype: String? = null,
                    @SerializedName("lyrics") val lyrics: Any? = null,
                    @SerializedName("music_creation_restriction_reason") val musicCreationRestrictionReason: Any? = null,
                    @SerializedName("overlap_duration_in_ms") val overlapDurationInMs: Long? = null,
                    @SerializedName("placeholder_profile_pic_url") val placeholderProfilePicUrl: String? = null,
                    @SerializedName("previous_trend_rank") val previousTrendRank: Any? = null,
                    @SerializedName("progressive_download_url") val progressiveDownloadUrl: String? = null,
                    @SerializedName("reactive_audio_download_url") val reactiveAudioDownloadUrl: Any? = null,
                    @SerializedName("related_audios") val relatedAudios: Any? = null,
                    @SerializedName("sanitized_title") val sanitizedTitle: Any? = null,
                    @SerializedName("should_allow_music_editing") val shouldAllowMusicEditing: Boolean? = null,
                    @SerializedName("should_mute_audio") val shouldMuteAudio: Boolean? = null,
                    @SerializedName("should_mute_audio_reason") val shouldMuteAudioReason: String? = null,
                    @SerializedName("should_mute_audio_reason_type") val shouldMuteAudioReasonType: Any? = null,
                    @SerializedName("should_render_soundwave") val shouldRenderSoundwave: Boolean? = null,
                    @SerializedName("song_monetization_info") val songMonetizationInfo: Any? = null,
                    @SerializedName("spotify_track_metadata") val spotifyTrackMetadata: Any? = null,
                    @SerializedName("subtitle") val subtitle: String? = null,
                    @SerializedName("title") val title: String? = null,
                    @SerializedName("trend_rank") val trendRank: Any? = null,
                    @SerializedName("user_notes") val userNotes: Any? = null,
                    @SerializedName("web_30s_preview_download_url") val web30sPreviewDownloadUrl: Any? = null
                ) {

                    @Immutable
                    data class AudioMutingInfo(
                        @SerializedName("allow_audio_editing") val allowAudioEditing: Boolean? = null,
                        @SerializedName("mute_audio") val muteAudio: Boolean? = null,
                        @SerializedName("mute_reason_str") val muteReasonStr: String? = null,
                        @SerializedName("show_muted_audio_toast") val showMutedAudioToast: Boolean? = null
                    )
                }

                @Immutable
                data class OriginalSoundInfo(
                    @SerializedName("allow_creator_to_rename") val allowCreatorToRename: Boolean? = null,
                    @SerializedName("attributed_custom_audio_asset_id") val attributedCustomAudioAssetId: Any? = null,
                    @SerializedName("audio_asset_id") val audioAssetId: Long? = null,
                    @SerializedName("audio_asset_start_time_in_ms") val audioAssetStartTimeInMs: Long? = null,
                    @SerializedName("audio_filter_infos") val audioFilterInfos: List<Any>? = null,
                    @SerializedName("audio_parts") val audioParts: List<Any>? = null,
                    @SerializedName("audio_parts_by_filter") val audioPartsByFilter: List<Any>? = null,
                    @SerializedName("can_remix_be_shared_to_fb") val canRemixBeSharedToFb: Any? = null,
                    @SerializedName("can_remix_be_shared_to_fb_expansion") val canRemixBeSharedToFbExpansion: Any? = null,
                    @SerializedName("consumption_info") val consumptionInfo: ConsumptionInfo? = null,
                    @SerializedName("dash_manifest") val dashManifest: String? = null,
                    @SerializedName("derived_content_start_time_in_composition_in_ms") val derivedContentStartTimeInCompositionInMs: Any? = null,
                    @SerializedName("duration_in_ms") val durationInMs: Long? = null,
                    @SerializedName("fb_downstream_use_xpost_metadata") val fbDownstreamUseXpostMetadata: FbDownstreamUseXpostMetadata? = null,
                    @SerializedName("formatted_clips_media_count") val formattedClipsMediaCount: Any? = null,
                    @SerializedName("hide_remixing") val hideRemixing: Boolean? = null,
                    @SerializedName("ig_artist") val igArtist: User? = null,
                    @SerializedName("is_audio_automatically_attributed") val isAudioAutomaticallyAttributed: Boolean? = null,
                    @SerializedName("is_eligible_for_audio_effects") val isEligibleForAudioEffects: Boolean? = null,
                    @SerializedName("is_eligible_for_vinyl_sticker") val isEligibleForVinylSticker: Boolean? = null,
                    @SerializedName("is_explicit") val isExplicit: Boolean? = null,
                    @SerializedName("is_original_audio_download_eligible") val isOriginalAudioDownloadEligible: Boolean? = null,
                    @SerializedName("is_reuse_disabled") val isReuseDisabled: Boolean? = null,
                    @SerializedName("is_xpost_from_fb") val isXpostFromFb: Any? = null,
                    @SerializedName("music_canonical_id") val musicCanonicalId: Any? = null,
                    @SerializedName("oa_owner_is_music_artist") val oaOwnerIsMusicArtist: Boolean? = null,
                    @SerializedName("original_audio_subtype") val originalAudioSubtype: String? = null,
                    @SerializedName("original_audio_title") val originalAudioTitle: String? = null,
                    @SerializedName("original_media_id") val originalMediaId: Long? = null,
                    @SerializedName("overlap_duration_in_ms") val overlapDurationInMs: Long? = null,
                    @SerializedName("previous_trend_rank") val previousTrendRank: Any? = null,
                    @SerializedName("progressive_download_url") val progressiveDownloadUrl: String? = null,
                    @SerializedName("should_allow_audio_editing") val shouldAllowAudioEditing: Boolean? = null,
                    @SerializedName("should_mute_audio") val shouldMuteAudio: Boolean? = null,
                    @SerializedName("time_created") val timeCreated: Long? = null,
                    @SerializedName("trend_rank") val trendRank: Any? = null,
                    @SerializedName("xpost_fb_creator_info") val xpostFbCreatorInfo: Any? = null
                ) {

                    @Immutable
                    data class ConsumptionInfo(
                        @SerializedName("display_labels") val displayLabels: Any? = null,
                        @SerializedName("display_labels_with_translations") val displayLabelsWithTranslations: Any? = null,
                        @SerializedName("display_media_id") val displayMediaId: Any? = null,
                        @SerializedName("inline_audio_label") val inlineAudioLabel: Any? = null,
                        @SerializedName("is_bookmarked") val isBookmarked: Boolean? = null,
                        @SerializedName("is_trending_in_clips") val isTrendingInClips: Boolean? = null,
                        @SerializedName("should_mute_audio_reason") val shouldMuteAudioReason: String? = null,
                        @SerializedName("should_mute_audio_reason_type") val shouldMuteAudioReasonType: Any? = null,
                        @SerializedName("user_notes") val userNotes: Any? = null
                    )

                    @Immutable
                    data class FbDownstreamUseXpostMetadata(
                        @SerializedName("downstream_use_xpost_deny_reason") val downstreamUseXpostDenyReason: String? = null
                    )
                }
            }

            @Immutable
            data class ItemUser(
                @SerializedName("id") val id: String? = null,
                @SerializedName("is_private") val isPrivate: Boolean? = null,
                @SerializedName("pk") val pk: Long? = null,
                @SerializedName("strong_id__") val strongId: String? = null
            )
        }
    }

    @Immutable
    data class User(
        @SerializedName("full_name") val fullName: String? = null,
        @SerializedName("id") val id: String? = null,
        @SerializedName("is_verified") val isVerified: Boolean? = null,
        @SerializedName("profile_pic_url") val profilePicUrl: String? = null,
        @SerializedName("username") val username: String? = null,
        @Transient @SerializedName("aigm_account_label_info") val aigmAccountLabelInfo: AigmAccountLabelInfo? = null,
        @Transient @SerializedName("fbid_v2") val fbidV2: Long? = null,
        @Transient @SerializedName("friendship_status") val friendshipStatus: FriendshipStatus? = null,
        @Transient @SerializedName("interop_messaging_user_fbid") val interopMessagingUserFbid: Long? = null,
        @Transient @SerializedName("is_creator_agent_enabled") val isCreatorAgentEnabled: Boolean? = null,
        @Transient @SerializedName("is_private") val isPrivate: Boolean? = null,
        @Transient @SerializedName("is_ring_creator") val isRingCreator: Boolean? = null,
        @Transient @SerializedName("is_screenshot_blocking_enabled") val isScreenshotBlockingEnabled: Boolean? = null,
        @Transient @SerializedName("pk") val pk: Long? = null,
        @Transient @SerializedName("pk_id") val pkId: String? = null,
        @Transient @SerializedName("profile_pic_id") val profilePicId: String? = null,
        @Transient @SerializedName("show_ring_award") val showRingAward: Boolean? = null,
        @Transient @SerializedName("strong_id__") val strongId: String? = null,
        @Transient @SerializedName("transparency_product_enabled") val transparencyProductEnabled: Boolean? = null
    ) {

        @Immutable
        data class AigmAccountLabelInfo(
            @SerializedName("attribution_label_text") val attributionLabelText: String? = null,
            @SerializedName("is_auto_detected") val isAutoDetected: Boolean? = null,
            @SerializedName("is_enabled") val isEnabled: Boolean? = null,
            @SerializedName("is_manually_enabled") val isManuallyEnabled: Boolean? = null
        )

        @Immutable
        data class FriendshipStatus(
            @SerializedName("following") val following: Boolean? = null,
            @SerializedName("incoming_request") val incomingRequest: Boolean? = null,
            @SerializedName("is_bestie") val isBestie: Boolean? = null,
            @SerializedName("is_feed_favorite") val isFeedFavorite: Boolean? = null,
            @SerializedName("is_private") val isPrivate: Boolean? = null,
            @SerializedName("is_restricted") val isRestricted: Boolean? = null,
            @SerializedName("outgoing_request") val outgoingRequest: Boolean? = null
        )
    }

    @Immutable
    data class ImageVersions(
        @SerializedName("candidates") val candidates: List<Candidate>? = null
    ) {

        @Immutable
        data class Candidate(
            @SerializedName("url") val url: String? = null,
            @Transient @SerializedName("estimated_scans_sizes") val estimatedScansSizes: List<Int>? = null,
            @Transient @SerializedName("height") val height: Int? = null,
            @Transient @SerializedName("is_spatial_image") val isSpatialImage: Boolean? = null,
            @Transient @SerializedName("scans_profile") val scansProfile: String? = null,
            @Transient @SerializedName("width") val width: Int? = null
        )
    }

    @Immutable
    data class VideoVersion(
        @SerializedName("url") val url: String? = null,
        @Transient @SerializedName("bandwidth") val bandwidth: Long? = null,
        @Transient @SerializedName("fallback") val fallback: Any? = null,
        @Transient @SerializedName("height") val height: Int? = null,
        @Transient @SerializedName("id") val id: String? = null,
        @Transient @SerializedName("progressive_identifier") val progressiveIdentifier: String? = null,
        @Transient @SerializedName("type") val type: Int? = null,
        @Transient @SerializedName("url_expiration_timestamp_us") val urlExpirationTimestampUs: Any? = null,
        @Transient @SerializedName("width") val width: Int? = null
    )

    @Immutable
    data class ReelMention(
        @SerializedName("display_type") val displayType: String? = null,
        @SerializedName("user") val user: User? = null,
        @SerializedName("x") val x: Double? = null,
        @SerializedName("y") val y: Double? = null,
        @Transient @SerializedName("custom_text_color") val customTextColor: Any? = null,
        @Transient @SerializedName("end_time_ms") val endTimeMs: Long? = null,
        @Transient @SerializedName("height") val height: Double? = null,
        @Transient @SerializedName("id") val id: String? = null,
        @Transient @SerializedName("is_fb_sticker") val isFbSticker: Int? = null,
        @Transient @SerializedName("is_hidden") val isHidden: Int? = null,
        @Transient @SerializedName("is_pinned") val isPinned: Int? = null,
        @Transient @SerializedName("is_sticker") val isSticker: Int? = null,
        @Transient @SerializedName("rotation") val rotation: Double? = null,
        @Transient @SerializedName("start_time_ms") val startTimeMs: Long? = null,
        @Transient @SerializedName("width") val width: Double? = null,
        @Transient @SerializedName("z") val z: Int? = null
    )
}
