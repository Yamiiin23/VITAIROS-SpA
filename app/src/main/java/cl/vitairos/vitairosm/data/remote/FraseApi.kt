package cl.vitairos.vitairosm.data.remote

import retrofit2.http.GET

data class FraseResponse(
    val id: Int,
    val quote: String,
    val author: String
)

interface FraseApi {

    @GET("quotes/random")
    suspend fun obtenerFrase(): FraseResponse
}