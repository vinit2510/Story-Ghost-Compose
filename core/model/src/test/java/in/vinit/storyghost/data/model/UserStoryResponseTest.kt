package `in`.vinit.storyghost.data.model

import com.google.gson.Gson
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class UserStoryResponseTest {

    private val gson = Gson()

    @Test
    fun `allReelsMedia returns items from native mobile reels_media array format`() {
        val json = """
            {
              "reels_media": [
                {
                  "id": "29142288954",
                  "latest_reel_media": 1793711774,
                  "items": [
                    {
                      "id": "item_native_1",
                      "pk": "item_native_1",
                      "media_type": 1,
                      "taken_at": 1793711774
                    }
                  ]
                }
              ],
              "status": "ok"
            }
        """.trimIndent()

        val response = gson.fromJson(json, UserStoryResponse::class.java)

        assertEquals(1, response.allReelsMedia.size)
        val reel = response.allReelsMedia.first()
        assertEquals("29142288954", reel.id)
        assertEquals(1, reel.items?.size)
        assertEquals("item_native_1", reel.items?.first()?.pk)
        assertEquals("ok", response.status)
    }

    @Test
    fun `allReelsMedia returns items from native mobile reels map format`() {
        val json = """
            {
              "reels": {
                "user_map_1": {
                  "id": "user_map_1",
                  "items": [
                    {
                      "id": "item_map_1",
                      "pk": "item_map_1",
                      "media_type": 2
                    }
                  ]
                }
              },
              "status": "ok"
            }
        """.trimIndent()

        val response = gson.fromJson(json, UserStoryResponse::class.java)

        assertEquals(1, response.allReelsMedia.size)
        val reel = response.allReelsMedia.first()
        assertEquals("user_map_1", reel.id)
        assertEquals(1, reel.items?.size)
        assertEquals("item_map_1", reel.items?.first()?.pk)
    }

    @Test
    fun `allReelsMedia returns empty list when reels_media and reels are null`() {
        val emptyResponse = UserStoryResponse()
        assertTrue(emptyResponse.allReelsMedia.isEmpty())
    }

    @Test
    fun `allMentions resolves from native reel_mentions format`() {
        val json = """
            {
              "reels_media": [
                {
                  "id": "reel_1",
                  "items": [
                    {
                      "id": "item_1",
                      "reel_mentions": [
                        {
                          "x": 0.61,
                          "y": 1.05,
                          "width": 0.40,
                          "height": 0.06,
                          "user": {
                            "id": "4190135070",
                            "pk": 4190135070,
                            "username": "chokshi.devang",
                            "full_name": "Devang Chokshi"
                          }
                        }
                      ]
                    }
                  ]
                }
              ]
            }
        """.trimIndent()

        val response = gson.fromJson(json, UserStoryResponse::class.java)
        val item = response.allReelsMedia.first().items?.first()
        assertNotNull(item)
        val mentions = item!!.allMentions
        assertEquals(1, mentions.size)
        assertEquals("chokshi.devang", mentions[0].username)
        assertEquals("Devang Chokshi", mentions[0].fullName)
        assertEquals(0.61, mentions[0].x, 0.001)
        assertEquals(1.05, mentions[0].y, 0.001)
    }

    @Test
    fun `allMentions resolves from legacy story_bloks_stickers format`() {
        val json = """
            {
              "reels_media": [
                {
                  "id": "reel_1",
                  "items": [
                    {
                      "id": "item_1",
                      "story_bloks_stickers": [
                        {
                          "x": 0.5,
                          "y": 0.5,
                          "bloks_sticker": {
                            "sticker_data": {
                              "ig_mention": {
                                "username": "janedoe",
                                "full_name": "Jane Doe"
                              }
                            }
                          }
                        }
                      ]
                    }
                  ]
                }
              ]
            }
        """.trimIndent()

        val response = gson.fromJson(json, UserStoryResponse::class.java)
        val item = response.allReelsMedia.first().items?.first()
        assertNotNull(item)
        val mentions = item!!.allMentions
        assertEquals(1, mentions.size)
        assertEquals("janedoe", mentions[0].username)
        assertEquals("Jane Doe", mentions[0].fullName)
        assertEquals(0.5, mentions[0].x, 0.001)
        assertEquals(0.5, mentions[0].y, 0.001)
    }
}
