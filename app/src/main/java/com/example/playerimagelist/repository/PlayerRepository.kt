package com.example.playerimagelist.repository

import com.example.playerimagelist.model.Player
import com.example.playerimagelist.network.ApiService
import com.example.playerimagelist.network.RetrofitInstance
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
class PlayerRepository(private val apiService: ApiService) {
    suspend fun getPlayerStats(playersId:List<Int>): List<Player> = coroutineScope {
        playersId.map{ playerId->
            async{
                try{
                    apiService.getPlayerStats(playerId, RetrofitInstance.ACCESS_TOKEN).response.player
                }catch (e: Exception){
                    null
                }
            }
        }.mapNotNull { it.await() }
    }
}