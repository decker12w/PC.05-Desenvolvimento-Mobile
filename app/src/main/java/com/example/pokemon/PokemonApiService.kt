package com.example.pokemon

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

data class Pokemon(
    val id: Int,
    val name: String,
    val imageUrl: String,
    val types: String
)

data class PokemonListResponse(val results: List<PokemonListResult>)
data class PokemonListResult(val name: String, val url: String)
data class PokemonDetailResponse(val id: Int, val types: List<TypeSlot>)
data class TypeSlot(val type: TypeDetail)
data class TypeDetail(val name: String)

interface PokemonApiService {
    @GET("pokemon")
    suspend fun getPokemonList(@Query("limit") limit: Int = 100): PokemonListResponse

    @GET("pokemon/{id}")
    suspend fun getPokemonById(@Path("id") id: Int): PokemonDetailResponse
}

object RetrofitClient {
    val api: PokemonApiService by lazy {
        Retrofit.Builder()
            .baseUrl("https://pokeapi.co/api/v2/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(PokemonApiService::class.java)
    }
}
