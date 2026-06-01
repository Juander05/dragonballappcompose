package mx.unam.dragonballappcompose.data.models

import com.google.gson.annotations.SerializedName

data class CharacterResponse(
    @SerializedName("items") val items: List<Character>,
    @SerializedName("meta")  val meta: Meta
)

data class Character(
    @SerializedName("id")          val id: Int,
    @SerializedName("name")        val name: String,
    @SerializedName("ki")          val ki: String,
    @SerializedName("maxKi")       val maxKi: String,
    @SerializedName("race")        val race: String,
    @SerializedName("gender")      val gender: String,
    @SerializedName("description") val description: String,
    @SerializedName("image")       val image: String,
    @SerializedName("affiliation") val affiliation: String
)

data class Meta(
    @SerializedName("totalItems")   val totalItems: Int,
    @SerializedName("itemCount")    val itemCount: Int,
    @SerializedName("itemsPerPage") val itemsPerPage: Int,
    @SerializedName("totalPages")   val totalPages: Int,
    @SerializedName("currentPage")  val currentPage: Int
)