package `in`.vinit.storyghost.data.model

import androidx.compose.runtime.Immutable

/**
 * UI layer model representing an Instagram user's profile info (e.g. in logout dialogs, account info).
 *
 * Decouples the UI layer from the [UserInfoResponse] network DTO.
 */
@Immutable
data class UserProfileUiModel(
    val id: String = "",
    val username: String = "",
    val fullName: String = "",
    val profilePicUrl: String = "",
    val isVerified: Boolean = false
)

/**
 * Maps [UserInfoResponse] DTO to [UserProfileUiModel].
 */
fun UserInfoResponse.toUiModel(): UserProfileUiModel {
    val u = user
    return UserProfileUiModel(
        id = u?.id ?: u?.pk?.toString().orEmpty(),
        username = u?.username.orEmpty(),
        fullName = u?.fullName.orEmpty(),
        profilePicUrl = u?.profilePicUrl.orEmpty(),
        isVerified = u?.isVerified ?: false
    )
}
