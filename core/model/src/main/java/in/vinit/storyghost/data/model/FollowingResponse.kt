package `in`.vinit.storyghost.data.model

import androidx.compose.runtime.Immutable
import com.google.gson.annotations.SerializedName

/**
 * Direct mapping of the Instagram Following API response (`api/v1/friendships/{userId}/following/`).
 *
 * Unused fields are marked `@Transient` and grouped at the bottom so Gson skips deserializing
 * them while keeping the schema documented for contributors. Move a field above and remove
 * `@Transient` (after verifying its live JSON type) before using it.
 */
@Immutable
data class FollowingResponse(
    @SerializedName("has_more") val hasMore: Boolean? = null,
    @SerializedName("next_max_id") val nextMaxId: String? = null,
    @SerializedName("status") val status: String? = null,
    @SerializedName("users") val users: List<User>? = null,
    @Transient @SerializedName("big_list") val bigList: Boolean? = null,
    @Transient @SerializedName("follow_ranking_token") val followRankingToken: String? = null,
    @Transient @SerializedName("hidden_following_account_count") val hiddenFollowingAccountCount: Int? = null,
    @Transient @SerializedName("page_size") val pageSize: Int? = null,
    @Transient @SerializedName("should_limit_list_of_followers") val shouldLimitListOfFollowers: Boolean? = null,
    @Transient @SerializedName("should_limit_list_of_followings") val shouldLimitListOfFollowings: Boolean? = null,
    @Transient @SerializedName("show_spam_follow_request_tab") val showSpamFollowRequestTab: Boolean? = null,
    @Transient @SerializedName("use_clickable_see_more") val useClickableSeeMore: Boolean? = null
) {

    @Immutable
    data class User(
        @SerializedName("id") val id: String? = null,
        @SerializedName("is_verified") val isVerified: Boolean? = null,
        @SerializedName("latest_reel_media") val latestReelMedia: Long? = null,
        @SerializedName("profile_pic_url") val profilePicUrl: String? = null,
        @SerializedName("username") val username: String? = null,
        @Transient @SerializedName("account_badges") val accountBadges: List<Any>? = null,
        @Transient @SerializedName("fbid_v2") val fbidV2: Long? = null,
        @Transient @SerializedName("full_name") val fullName: String? = null,
        @Transient @SerializedName("has_anonymous_profile_picture") val hasAnonymousProfilePicture: Boolean? = null,
        @Transient @SerializedName("is_favorite") val isFavorite: Boolean? = null,
        @Transient @SerializedName("is_private") val isPrivate: Boolean? = null,
        @Transient @SerializedName("pk") val pk: Long? = null,
        @Transient @SerializedName("pk_id") val pkId: String? = null,
        @Transient @SerializedName("profile_pic_id") val profilePicId: String? = null,
        @Transient @SerializedName("reel_media_seen_timestamp") val reelMediaSeenTimestamp: Long? = null,
        @Transient @SerializedName("strong_id__") val strongId: String? = null,
        @Transient @SerializedName("third_party_downloads_enabled") val thirdPartyDownloadsEnabled: Int? = null,
        @Transient @SerializedName("unseen_count") val unseenCount: Int? = null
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
