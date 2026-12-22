package `in`.vinit.storyghost.data.model

import androidx.compose.runtime.Immutable
import com.google.gson.annotations.SerializedName

/**
 * Mapping of the Instagram User Info API response (`api/v1/users/{userId}/info/`).
 *
 * Intentionally scoped to core identity, profile media, bio/links, counts, and public status fields;
 * internal account-management, moderation, shopping, and supervision flags are omitted.
 */
@Immutable
data class UserInfoResponse(
    @SerializedName("user") val user: User? = null,
    @SerializedName("status") val status: String? = null
) {

    @Immutable
    data class User(
        @SerializedName("pk") val pk: Long? = null,
        @SerializedName("pk_id") val pkId: String? = null,
        @SerializedName("id") val id: String? = null,
        @SerializedName("strong_id__") val strongId: String? = null,
        @SerializedName("username") val username: String? = null,
        @SerializedName("full_name") val fullName: String? = null,
        @SerializedName("biography") val biography: String? = null,
        @SerializedName("external_url") val externalUrl: String? = null,
        @SerializedName("bio_links") val bioLinks: List<BioLink>? = null,
        @SerializedName("profile_pic_url") val profilePicUrl: String? = null,
        @SerializedName("profile_pic_id") val profilePicId: String? = null,
        @SerializedName("hd_profile_pic_url_info") val hdProfilePicUrlInfo: ProfilePicInfo? = null,
        @SerializedName("hd_profile_pic_versions") val hdProfilePicVersions: List<ProfilePicInfo>? = null,
        @SerializedName("has_anonymous_profile_picture") val hasAnonymousProfilePicture: Boolean? = null,
        @SerializedName("follower_count") val followerCount: Long? = null,
        @SerializedName("following_count") val followingCount: Long? = null,
        @SerializedName("media_count") val mediaCount: Int? = null,
        @SerializedName("is_private") val isPrivate: Boolean? = null,
        @SerializedName("is_verified") val isVerified: Boolean? = null,
        @SerializedName("is_business") val isBusiness: Boolean? = null,
        @SerializedName("account_type") val accountType: Int? = null,
        @SerializedName("category") val category: String? = null,
        @SerializedName("has_highlight_reels") val hasHighlightReels: Boolean? = null,
        @SerializedName("latest_reel_media") val latestReelMedia: Long? = null,
        @SerializedName("pronouns") val pronouns: List<String>? = null
    ) {

        @Immutable
        data class ProfilePicInfo(
            @SerializedName("height") val height: Int? = null,
            @SerializedName("url") val url: String? = null,
            @SerializedName("width") val width: Int? = null
        )

        @Immutable
        data class BioLink(
            @SerializedName("title") val title: String? = null,
            @SerializedName("url") val url: String? = null,
            @SerializedName("lynx_url") val lynxUrl: String? = null,
            @SerializedName("link_type") val linkType: String? = null,
            @SerializedName("is_pinned") val isPinned: Boolean? = null,
            @SerializedName("is_verified") val isVerified: Boolean? = null
        )
    }
}
