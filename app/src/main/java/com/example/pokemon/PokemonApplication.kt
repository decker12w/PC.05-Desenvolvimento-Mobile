package com.example.pokemon

import android.app.Application
import androidx.room.Room

class PokemonApplication : Application() {
    val database by lazy {
        Room.databaseBuilder(this, AppDatabase::class.java, "pokemon-db").build()
    }
    val repository by lazy {
        PokemonRepository(RetrofitClient.api, database.pokemonDao())
    }
}
