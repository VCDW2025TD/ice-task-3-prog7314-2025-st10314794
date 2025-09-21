package com.example.memestreamquatro.db.data

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class GiphyResponse(
    val data: List<Gif>

) {
}