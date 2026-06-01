package mx.unam.dragonballappcompose.data.repository

import mx.unam.dragonballappcompose.data.models.Character
import mx.unam.dragonballappcompose.data.network.RetrofitClient

class CharacterRepository {

    private val apiService = RetrofitClient.apiService

    suspend fun searchCharacters(name: String): Result<List<Character>> {
        return try {
            val response = apiService.searchCharacters(name = name)
            if (response.isSuccessful) {
                // Ahora body() ya ES la lista, no necesitamos .items
                Result.success(response.body() ?: emptyList())
            } else {
                Result.failure(Exception("Error ${response.code()}: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getAllCharacters(page: Int = 1): Result<List<Character>> {
        return try {
            val response = apiService.getAllCharacters(page = page)
            if (response.isSuccessful) {
                Result.success(response.body()?.items ?: emptyList())
            } else {
                Result.failure(Exception("Error ${response.code()}: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}