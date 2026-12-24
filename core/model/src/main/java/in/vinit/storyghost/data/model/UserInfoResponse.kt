package `in`.vinit.storyghost.data.model

import androidx.compose.runtime.Immutable
import com.google.gson.annotations.SerializedName

/**
 * Mapping of the Instagram User Info API response (`api/v1/users/{userId}/info/`).
 *
 * Intentionally scoped to core identity, profile media, bio/links, counts, and public status fields;
 * internal account-management, moderation, shopping, and supervision flags are omitted.
 *
 * Unused fields are marked `@Transient` and grouped at the bottom so Gson skips deserializing
 * them while keeping the schema documented for contributors. Move a field above and remove
 * `@Transient` (after verifying its live JSON type) before using it.
 */
@Immutable
data class UserInfoResponse(
    @SerializedName("user") val user: User? = null,
    @SerializedName("status") val status: String? = null
) {

    @Immutable
    data class User(
        @SerializedName("id") val id: String? = null,
        @SerializedName("username") val username: String? = null,
        @SerializedName("full_name") val fullName: String? = null,
        @SerializedName("bio_links") val bioLinks: List<BioLink>? = null,
        @SerializedName("profile_pic_url") val profilePicUrl: String? = null,
        @SerializedName("hd_profile_pic_url_info") val hdProfilePicUrlInfo: ProfilePicInfo? = null,
        @SerializedName("follower_count") val followerCount: Long? = null,
        @SerializedName("is_verified") val isVerified: Boolean? = null,
        @SerializedName("account_type") val accountType: Int? = null,
        @SerializedName("category") val category: String? = null,
        @Transient @SerializedName("pk") val pk: Long? = null,
        @Transient @SerializedName("pk_id") val pkId: String? = null,
        @Transient @SerializedName("strong_id__") val strongId: String? = null,
        @Transient @SerializedName("biography") val biography: String? = null,
        @Transient @SerializedName("external_url") val externalUrl: String? = null,
        @Transient @SerializedName("profile_pic_id") val profilePicId: String? = null,
        @Transient @SerializedName("hd_profile_pic_versions") val hdProfilePicVersions: List<ProfilePicInfo>? = null,
        @Transient @SerializedName("has_anonymous_profile_picture") val hasAnonymousProfilePicture: Boolean? = null,
        @Transient @SerializedName("following_count") val followingCount: Long? = null,
        @Transient @SerializedName("media_count") val mediaCount: Int? = null,
        @Transient @SerializedName("is_private") val isPrivate: Boolean? = null,
        @Transient @SerializedName("is_business") val isBusiness: Boolean? = null,
        @Transient @SerializedName("has_highlight_reels") val hasHighlightReels: Boolean? = null,
        @Transient @SerializedName("latest_reel_media") val latestReelMedia: Long? = null,
        @Transient @SerializedName("pronouns") val pronouns: List<String>? = null
    ) {

        @Immutable
        data class ProfilePicInfo(
            @SerializedName("url") val url: String? = null,
            @Transient @SerializedName("height") val height: Int? = null,
            @Transient @SerializedName("width") val width: Int? = null
        )

        @Immutable
        data class BioLink(
            @SerializedName("title") val title: String? = null,
            @Transient @SerializedName("url") val url: String? = null,
            @Transient @SerializedName("lynx_url") val lynxUrl: String? = null,
            @Transient @SerializedName("link_type") val linkType: String? = null,
            @Transient @SerializedName("is_pinned") val isPinned: Boolean? = null,
            @Transient @SerializedName("is_verified") val isVerified: Boolean? = null
        )
    }
}
