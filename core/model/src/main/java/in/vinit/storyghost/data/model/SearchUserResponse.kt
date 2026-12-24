package `in`.vinit.storyghost.data.model

import androidx.compose.runtime.Immutable
import com.google.gson.annotations.SerializedName

/**
 * Direct mapping of the Instagram User Search API response (`api/v1/users/search/?q={query}`).
 *
 * Unused fields are marked `@Transient` and grouped at the bottom so Gson skips deserializing
 * them while keeping the schema documented for contributors. Move a field above and remove
 * `@Transient` (after verifying its live JSON type) before using it.
 */
@Immutable
data class SearchUserResponse(
    @SerializedName("status") val status: String? = null,
    @SerializedName("users") val users: List<User>? = null,
    @Transient @SerializedName("clear_client_cache") val clearClientCache: Boolean? = null,
    @Transient @SerializedName("has_more") val hasMore: Boolean? = null,
    @Transient @SerializedName("num_results") val numResults: Int? = null,
    @Transient @SerializedName("rank_token") val rankToken: String? = null
) {

    @Immutable
    data class User(
        @SerializedName("id") val id: String? = null,
        @SerializedName("is_verified") val isVerified: Boolean? = null,
        @SerializedName("profile_pic_url") val profilePicUrl: String? = null,
        @SerializedName("username") val username: String? = null,
        @Transient @SerializedName("account_badges") val accountBadges: List<Any>? = null,
        @Transient @SerializedName("aigm_account_label_info") val aigmAccountLabelInfo: AigmAccountLabelInfo? = null,
        @Transient @SerializedName("fbid_v2") val fbidV2: Long? = null,
        @Transient @SerializedName("friendship_status") val friendshipStatus: FriendshipStatus? = null,
        @Transient @SerializedName("full_name") val fullName: String? = null,
        @Transient @SerializedName("has_anonymous_profile_picture") val hasAnonymousProfilePicture: Boolean? = null,
        @Transient @SerializedName("has_opt_eligible_shop") val hasOptEligibleShop: Boolean? = null,
        @Transient @SerializedName("is_private") val isPrivate: Boolean? = null,
        @Transient @SerializedName("is_ring_creator") val isRingCreator: Boolean? = null,
        @Transient @SerializedName("is_verified_search_boosted") val isVerifiedSearchBoosted: Boolean? = null,
        @Transient @SerializedName("latest_reel_media") val latestReelMedia: Long? = null,
        @Transient @SerializedName("pk") val pk: Long? = null,
        @Transient @SerializedName("pk_id") val pkId: String? = null,
        @Transient @SerializedName("profile_pic_id") val profilePicId: String? = null,
        @Transient @SerializedName("profile_update_info") val profileUpdateInfo: List<Any>? = null,
        @Transient @SerializedName("search_social_context") val searchSocialContext: String? = null,
        @Transient @SerializedName("search_social_context_snippet_type") val searchSocialContextSnippetType: String? = null,
        @Transient @SerializedName("should_show_category") val shouldShowCategory: Boolean? = null,
        @Transient @SerializedName("show_ig_app_switcher_badge") val showIgAppSwitcherBadge: Boolean? = null,
        @Transient @SerializedName("show_ring_award") val showRingAward: Boolean? = null,
        @Transient @SerializedName("show_text_post_app_badge") val showTextPostAppBadge: Boolean? = null,
        @Transient @SerializedName("social_context") val socialContext: String? = null,
        @Transient @SerializedName("strong_id__") val strongId: String? = null,
        @Transient @SerializedName("third_party_downloads_enabled") val thirdPartyDownloadsEnabled: Int? = null,
        @Transient @SerializedName("unseen_count") val unseenCount: Int? = null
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
}

/**
 * Maps [SearchUserResponse.User] DTO to [StoryUser].
 */
fun SearchUserResponse.User.toStoryUser(): StoryUser? {
    val resolvedId = id?.takeIf { it.isNotEmpty() } ?: return null
    return StoryUser(
        id = resolvedId,
        username = username,
        profilePicUrl = profilePicUrl,
        isVerified = isVerified ?: false
    )
}

/**
 * Maps search results from [SearchUserResponse] to a list of [StoryUser].
 */
fun SearchUserResponse.toStoryUsers(): List<StoryUser> {
    return users?.mapNotNull { it.toStoryUser() }.orEmpty()
}
