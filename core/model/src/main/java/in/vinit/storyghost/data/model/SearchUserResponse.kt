package `in`.vinit.storyghost.data.model

import androidx.compose.runtime.Immutable
import com.google.gson.annotations.SerializedName

/**
 * Direct mapping of the Instagram User Search API response (`api/v1/users/search/?q={query}`).
 */
@Immutable
data class SearchUserResponse(
    @SerializedName("clear_client_cache") val clearClientCache: Boolean? = null,
    @SerializedName("has_more") val hasMore: Boolean? = null,
    @SerializedName("num_results") val numResults: Int? = null,
    @SerializedName("rank_token") val rankToken: String? = null,
    @SerializedName("status") val status: String? = null,
    @SerializedName("users") val users: List<User>? = null
) {

    @Immutable
    data class User(
        @SerializedName("account_badges") val accountBadges: List<Any>? = null,
        @SerializedName("aigm_account_label_info") val aigmAccountLabelInfo: AigmAccountLabelInfo? = null,
        @SerializedName("fbid_v2") val fbidV2: Long? = null,
        @SerializedName("friendship_status") val friendshipStatus: FriendshipStatus? = null,
        @SerializedName("full_name") val fullName: String? = null,
        @SerializedName("has_anonymous_profile_picture") val hasAnonymousProfilePicture: Boolean? = null,
        @SerializedName("has_opt_eligible_shop") val hasOptEligibleShop: Boolean? = null,
        @SerializedName("id") val id: String? = null,
        @SerializedName("is_private") val isPrivate: Boolean? = null,
        @SerializedName("is_ring_creator") val isRingCreator: Boolean? = null,
        @SerializedName("is_verified") val isVerified: Boolean? = null,
        @SerializedName("is_verified_search_boosted") val isVerifiedSearchBoosted: Boolean? = null,
        @SerializedName("latest_reel_media") val latestReelMedia: Long? = null,
        @SerializedName("pk") val pk: Long? = null,
        @SerializedName("pk_id") val pkId: String? = null,
        @SerializedName("profile_pic_id") val profilePicId: String? = null,
        @SerializedName("profile_pic_url") val profilePicUrl: String? = null,
        @SerializedName("profile_update_info") val profileUpdateInfo: List<Any>? = null,
        @SerializedName("search_social_context") val searchSocialContext: String? = null,
        @SerializedName("search_social_context_snippet_type") val searchSocialContextSnippetType: String? = null,
        @SerializedName("should_show_category") val shouldShowCategory: Boolean? = null,
        @SerializedName("show_ig_app_switcher_badge") val showIgAppSwitcherBadge: Boolean? = null,
        @SerializedName("show_ring_award") val showRingAward: Boolean? = null,
        @SerializedName("show_text_post_app_badge") val showTextPostAppBadge: Boolean? = null,
        @SerializedName("social_context") val socialContext: String? = null,
        @SerializedName("strong_id__") val strongId: String? = null,
        @SerializedName("third_party_downloads_enabled") val thirdPartyDownloadsEnabled: Int? = null,
        @SerializedName("unseen_count") val unseenCount: Int? = null,
        @SerializedName("username") val username: String? = null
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
