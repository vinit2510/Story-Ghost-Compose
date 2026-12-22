package `in`.vinit.storyghost.data.remote.user

import `in`.vinit.storyghost.data.model.SearchUserResponse
import `in`.vinit.storyghost.data.model.UserInfoResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Retrofit interface defining endpoints for Instagram user profile data and user search.
 */
interface UserAPI {

    /**
     * Fetches user profile information for a given user ID via Instagram mobile users info endpoint.
     *
     * @param userId The Instagram user ID whose profile is retrieved.
     * @return [UserInfoResponse] containing profile details.
     */
    @GET("api/v1/users/{userId}/info/")
    suspend fun getUserInfoByUserId(
        @Path("userId") userId: String
    ): UserInfoResponse

    /**
     * Searches users matching a query string via Instagram native user search endpoint.
     *
     * @param query The search query string (username or name).
     * @return [SearchUserResponse] containing matching user search results.
     */
    @GET("api/v1/users/search/")
    suspend fun searchUsersByQuery(
        @Query("q") query: String
    ): SearchUserResponse
}
