package `in`.vinit.storyghost.data.model

import com.google.gson.Gson
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

class UserStoryResponseTest {

    private val gson = Gson()

    @Test
    fun `parses native reels map format with numeric reel id`() {
        val json = """
            {
              "reels": {
                "123456": {
                  "id": 123456,
                  "latest_reel_media": 1793711774,
                  "media_count": 1,
                  "items": [
                    {
                      "id": "9000000000000001_123456",
                      "pk": 9000000000000001,
                      "media_type": 1,
                      "taken_at": 1793711774
                    }
                  ]
                }
              },
              "should_pin_ai_content_label": false,
              "status": "ok"
            }
        """.trimIndent()

        val response = gson.fromJson(json, UserStoryResponse::class.java)

        val reel = response.reels?.get("123456")
        assertNotNull(reel)
        assertEquals("123456", reel?.id)
        assertEquals(1, reel?.items?.size)
        assertEquals(9000000000000001L, reel?.items?.first()?.pk)
        assertEquals(false, response.shouldPinAiContentLabel)
        assertEquals("ok", response.status)
    }

    @Test
    fun `parses native reels map format with string highlight reel id and reel_mentions`() {
        val json = """
            {
              "reels": {
                "highlight:987654321": {
                  "id": "highlight:987654321",
                  "title": "Sample Highlight",
                  "items": [
                    {
                      "id": "9000000000000002_123456",
                      "pk": 9000000000000002,
                      "media_type": 2,
                      "reel_mentions": [
                        {
                          "x": 0.61,
                          "y": 1.05,
                          "width": 0.40,
                          "height": 0.06,
                          "is_hidden": 0,
                          "display_type": "mention_username",
                          "user": {
                            "id": "444555666",
                            "pk": 444555666,
                            "pk_id": "444555666",
                            "username": "tagged_user",
                            "full_name": "Tagged User"
                          }
                        }
                      ]
                    }
                  ]
                }
              },
              "status": "ok"
            }
        """.trimIndent()

        val response = gson.fromJson(json, UserStoryResponse::class.java)
        val reel = response.reels?.get("highlight:987654321")
        assertNotNull(reel)
        assertEquals("highlight:987654321", reel?.id)
        assertEquals("Sample Highlight", reel?.title)
        val mention = reel?.items?.first()?.reelMentions?.first()
        assertNotNull(mention)
        assertEquals("tagged_user", mention?.user?.username)
        assertEquals("Tagged User", mention?.user?.fullName)
        assertEquals(0.61, mention?.x ?: 0.0, 0.001)
        assertEquals(1.05, mention?.y ?: 0.0, 0.001)
        assertEquals("mention_username", mention?.displayType)
    }

    @Test
    fun `skips transient sticker and comment fields even when json types drift`() {
        val json = """
            {
              "reels": {
                "123456": {
                  "id": 123456,
                  "media_count": "unexpected_string",
                  "items": [
                    {
                      "id": "9000000000000003_123456",
                      "pk": 9000000000000003,
                      "media_type": 1,
                      "story_music_stickers": [
                        {
                          "x": 0.5,
                          "y": 0.72,
                          "width": "unexpected_string",
                          "height": 0.26585820895522,
                          "rotation": -12.5
                        }
                      ],
                      "story_feed_media": [
                        {
                          "rotation": 3.25
                        }
                      ],
                      "story_link_stickers": [
                        {
                          "rotation": 1.75
                        }
                      ],
                      "story_comments": [
                        {
                          "created_at": "not_a_timestamp"
                        }
                      ]
                    }
                  ]
                }
              },
              "status": "ok"
            }
        """.trimIndent()

        val response = gson.fromJson(json, UserStoryResponse::class.java)
        val reel = response.reels?.get("123456")
        assertNotNull(reel)
        assertNull(reel?.mediaCount)
        val item = reel?.items?.first()
        assertNotNull(item)
        assertEquals("9000000000000003_123456", item?.id)
        assertNull(item?.storyMusicStickers)
        assertNull(item?.storyFeedMedia)
        assertNull(item?.storyLinkStickers)
        assertNull(item?.storyComments)
    }

    @Test
    fun `empty response has null reels`() {
        val emptyResponse = UserStoryResponse()
        assertNull(emptyResponse.reels)
    }
}
