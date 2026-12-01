package cl.vitairos.vitairosm.data.remote

import cl.vitairos.vitairosm.data.local.MoodEntry
import retrofit2.http.*

interface RegistroApi {

    @GET("api/registros")
    suspend fun listar(): List<MoodEntry>

    @GET("api/registros/{id}")
    suspend fun buscar(
        @Path("id") id: Long
    ): MoodEntry

    @POST("api/registros")
    suspend fun crear(
        @Body registro: MoodEntry
    ): MoodEntry

    @PUT("api/registros/{id}")
    suspend fun actualizar(
        @Path("id") id: Long,
        @Body registro: MoodEntry
    ): MoodEntry

    @DELETE("api/registros/{id}")
    suspend fun eliminar(
        @Path("id") id: Long
    )
}