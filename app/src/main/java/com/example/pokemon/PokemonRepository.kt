package com.example.pokemon

import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope

class PokemonRepository(
    private val api: PokemonApiService,
    private val dao: PokemonDao
) {

    val pokemons = dao.getAllPokemons()

    suspend fun refreshPokemons() = coroutineScope {
        try {
            val response = api.getPokemonList()
            val pokemonEntities = response.results.map { networkPokemon ->
                async {
                    val id = networkPokemon.url
                        .trimEnd('/')
                        .split('/')
                        .last()
                        .toInt()

                    val details = try {
                        api.getPokemonById(id)
                    } catch (e: Exception) {
                        null
                    }

                    PokemonEntity(
                        id = id,
                        name = networkPokemon.name,
                        imageUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/$id.png",
                        types = details?.types?.joinToString(" / ") { it.type.name.replaceFirstChar { it.uppercase() } } ?: "Desconhecido"
                    )
                }
            }.awaitAll()

            dao.upsertAll(pokemonEntities)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
