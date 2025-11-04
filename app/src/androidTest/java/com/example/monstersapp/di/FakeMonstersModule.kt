package com.example.monstersapp.di

import com.example.monstersapp.model.BattleRequest
import com.example.monstersapp.model.BattleResponse
import com.example.monstersapp.model.Monster
import com.example.monstersapp.network.MonstersService
import dagger.Module
import dagger.Provides
import dagger.hilt.components.SingletonComponent
import dagger.hilt.testing.TestInstallIn
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor

@Module
@TestInstallIn(
    components = [SingletonComponent::class],
    replaces = [MonstersModule::class]
)
object FakeMonstersModule {

    private val FAKE_MONSTERS_LIST = listOf(
        Monster(
            id = "monster-1",
            name = "Dead Unicorn",
            attack = 60,
            defense = 40,
            hp = 10,
            speed = 80,
            type = "Type",
            imageUrl = "https://fsl-assessment-public-files.s3.amazonaws.com/assessment-cc-01/dead-unicorn.png"
        ),
        Monster(
            id = "monster-2",
            name = "Old Shark",
            attack = 50,
            defense = 20,
            hp = 80,
            speed = 90,
            type = "Type",
            imageUrl = "https://fsl-assessment-public-files.s3.amazonaws.com/assessment-cc-01/old-shark.png"
        ),
        Monster(
            id = "monster-3",
            name = "Red Dragon",
            attack = 90,
            defense = 80,
            hp = 90,
            speed = 70,
            type = "Type",
            imageUrl = "https://fsl-assessment-public-files.s3.amazonaws.com/assessment-cc-01/red-dragon.png"
        )
    )

    @Provides
    fun provideLoggerInterceptor(): Interceptor {
        return HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BODY }
    }

    @Provides
    fun provideOkHttpClient(interceptor: Interceptor): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(interceptor)
            .build()
    }

    @Provides
    fun provideMonstersService(client: OkHttpClient): MonstersService {
        return object : MonstersService {
            override suspend fun getMonsters(): List<Monster> = FAKE_MONSTERS_LIST
            override suspend fun startBattle(request: BattleRequest): BattleResponse {
                return BattleResponse(
                    FAKE_MONSTERS_LIST[0], false
                )
            }
        }
    }
}