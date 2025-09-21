package com.example.memestreamquatro.apiServices

import com.example.memestreamquatro.db.data.GiphyResponse
import retrofit2.http.GET

interface GiphyApiService {

    @GET("v1/gifs/trending?api_key=o1TpgXB3C2OY4XhmeRNDLbGROQUiy0DO&limit=15")
        suspend fun getTrending(): GiphyResponse
}