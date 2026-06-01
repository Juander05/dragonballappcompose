package mx.unam.dragonballappcompose.data.network

import mx.unam.dragonballappcompose.data.models.Character
import mx.unam.dragonballappcompose.data.models.CharacterResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    // ✅ Búsqueda por nombre — devuelve List<Character> directamente
    @GET("characters")
    suspend fun searchCharacters(
        @Query("name")  name: String,
        @Query("page")  page: Int = 1,
        @Query("limit") limit: Int = 10
    ): Response<List<Character>>

    // ✅ Todos los personajes — devuelve el objeto paginado normal
    @GET("characters")
    suspend fun getAllCharacters(
        @Query("page")  page: Int = 1,
        @Query("limit") limit: Int = 10
    ): Response<CharacterResponse>
}