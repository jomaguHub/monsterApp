package com.example.monstersapp.network

import com.example.monstersapp.model.BattleRequest
import com.example.monstersapp.model.BattleResponse
import com.example.monstersapp.model.Monster
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

/**
 * Used to connect to the monsters API to fetch monsters data
 */
interface MonstersService {
    @GET("monsters")
    suspend fun getMonsters(): List<Monster>

    @POST("battle")
    suspend fun startBattle(@Body request: BattleRequest): BattleResponse

    companion object {
        const val BASE_URL = "http://192.168.0.102:8000/"
    }
}