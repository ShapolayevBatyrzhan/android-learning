package com.example.trainjun.movie

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface TvMazeApi {
    @GET("shows")
    suspend fun getPage(@Query("page") page: Int): List<ShowDto>

    @GET("search/shows")
    suspend fun searchShows(@Query("q") query: String): List<ShowResultDto>

    @GET("shows/{id}")
    suspend fun getShowById(@Path("id") id: Int): ShowDto
}