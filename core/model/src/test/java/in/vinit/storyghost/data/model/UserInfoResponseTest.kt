package `in`.vinit.storyghost.data.model

import com.google.gson.Gson
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test

class UserInfoResponseTest {

    private val gson = Gson()

    @Test
    fun `parses UserInfoResponse fields including nested profile media and bio links`() {
        val json = """
            {
              "user": {
                "id": "42",
                "pk": 42,
                "pk_id": "42",
                "username": "sample_user",
                "full_name": "Sample User",
                "profile_pic_url": "https://example.com/pfp.jpg",
                "is_verified": true,
                "is_private": false,
                "follower_count": 1200,
                "account_type": 2,
                "category": "Creator",
                "hd_profile_pic_url_info": {
                  "url": "https://example.com/hd.jpg",
                  "width": 1080,
                  "height": 1080
                },
                "bio_links": [
                  {
                    "title": "Website",
                    "url": "https://example.com"
                  }
                ]
              },
              "status": "ok"
            }
        """.trimIndent()

        val response = gson.fromJson(json, UserInfoResponse::class.java)
        val user = response.user
        assertNotNull(user)
        assertEquals("42", user?.id)
        assertEquals("sample_user", user?.username)
        assertEquals(1200L, user?.followerCount)
        assertEquals(2, user?.accountType)
        assertEquals("Creator", user?.category)
        assertEquals("https://example.com/hd.jpg", user?.hdProfilePicUrlInfo?.url)
        assertEquals("Website", user?.bioLinks?.firstOrNull()?.title)
        assertEquals("ok", response.status)
    }
}
