package com.example.playerimagelist.network

import com.example.playerimagelist.model.PlayerApiResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {
    @GET("v2/players/{playerId}/stats")
    suspend fun getPlayerStats(
        @Path("playerId") playerId: Int,
        @Query("token") token: String
    ): PlayerApiResponse
}