package `in`.vinit.storyghost.data.model

import androidx.compose.runtime.Immutable
import com.google.gson.annotations.SerializedName

/**
 * Direct mapping of the Instagram Following API response (`api/v1/friendships/{userId}/following/`).
 */
@Immutable
data class FollowingResponse(
    @SerializedName("big_list") val bigList: Boolean? = null,
    @SerializedName("follow_ranking_token") val followRankingToken: String? = null,
    @SerializedName("has_more") val hasMore: Boolean? = null,
    @SerializedName("hidden_following_account_count") val hiddenFollowingAccountCount: Int? = null,
    @SerializedName("next_max_id") val nextMaxId: String? = null,
    @SerializedName("page_size") val pageSize: Int? = null,
    @SerializedName("should_limit_list_of_followers") val shouldLimitListOfFollowers: Boolean? = null,
    @SerializedName("should_limit_list_of_followings") val shouldLimitListOfFollowings: Boolean? = null,
    @SerializedName("show_spam_follow_request_tab") val showSpamFollowRequestTab: Boolean? = null,
    @SerializedName("status") val status: String? = null,
    @SerializedName("use_clickable_see_more") val useClickableSeeMore: Boolean? = null,
    @SerializedName("users") val users: List<User>? = null
) {

    @Immutable
    data class User(
        @SerializedName("account_badges") val accountBadges: List<Any>? = null,
        @SerializedName("fbid_v2") val fbidV2: Long? = null,
        @SerializedName("full_name") val fullName: String? = null,
        @SerializedName("has_anonymous_profile_picture") val hasAnonymousProfilePicture: Boolean? = null,
        @SerializedName("id") val id: String? = null,
        @SerializedName("is_favorite") val isFavorite: Boolean? = null,
        @SerializedName("is_private") val isPrivate: Boolean? = null,
        @SerializedName("is_verified") val isVerified: Boolean? = null,
        @SerializedName("latest_reel_media") val latestReelMedia: Long? = null,
        @SerializedName("pk") val pk: Long? = null,
        @SerializedName("pk_id") val pkId: String? = null,
        @SerializedName("profile_pic_id") val profilePicId: String? = null,
        @SerializedName("profile_pic_url") val profilePicUrl: String? = null,
        @SerializedName("reel_media_seen_timestamp") val reelMediaSeenTimestamp: Long? = null,
        @SerializedName("strong_id__") val strongId: String? = null,
        @SerializedName("third_party_downloads_enabled") val thirdPartyDownloadsEnabled: Int? = null,
        @SerializedName("unseen_count") val unseenCount: Int? = null,
        @SerializedName("username") val username: String? = null
    )
}

/**
 * Maps [FollowingResponse.User] DTO to [StoryUser].
 */
fun FollowingResponse.User.toStoryUser(): StoryUser? {
    val resolvedId = id?.takeIf { it.isNotEmpty() } ?: return null
    return StoryUser(
        id = resolvedId,
        username = username,
        profilePicUrl = profilePicUrl,
        isVerified = isVerified ?: false
    )
}

/**
 * Maps users with active stories from [FollowingResponse] to a list of [StoryUser].
 */
fun FollowingResponse.toActiveStoryUsers(): List<StoryUser> {
    return users
        ?.filter { (it.latestReelMedia ?: 0L) != 0L }
        ?.mapNotNull { it.toStoryUser() }
        ?: emptyList()
}
