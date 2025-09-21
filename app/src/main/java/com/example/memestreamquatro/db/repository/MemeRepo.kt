package com.example.memestreamquatro.db.repository

import android.nfc.Tag
import android.util.Log
import com.example.memestreamquatro.apiServices.GiphyApiService
import com.example.memestreamquatro.db.daos.MemeDao
import com.example.memestreamquatro.db.data.Gif
import com.example.memestreamquatro.db.data.MemePost

class MemeRepo(
    private val apiService: GiphyApiService,
    private val memeDao: MemeDao
) {
    suspend fun getMemes(isOnline: Boolean): List<MemePost> {
        return if (isOnline) {
            try {
                val response = apiService.getTrending()
//                val memes = response.data.map { gif ->
//                    MemePost(
//                        userId = "giphy", // or from API if available
//                        imageUrl = gif.images.original.url,
//                        caption = gif.title ?: "",
//                        lat = null,
//                        lng = null,
//                        timestamp = System.currentTimeMillis().toString(),
//                        synced = true
//                    )
//                }

                val memes = response.data.map {gif ->
                    gif.toMemePost(userId = "giphy", caption = gif.title ?: "")
                }
                // cache in DB
                memeDao.insertAll(memes)
                memes
            } catch (e: Exception) {
                // fallback to DB

                memeDao.getAllMemes()
            }
        } else {
            memeDao.getAllMemes()
        }
    }

    fun Gif.toMemePost(userId: String, caption: String): MemePost {
        return MemePost(
            userId = userId,
            imageUrl = this.images.original.url,
            caption = caption,
            lat = null,
            lng = null,
            timestamp = System.currentTimeMillis().toString(),
            synced = true
        )
    }

}
