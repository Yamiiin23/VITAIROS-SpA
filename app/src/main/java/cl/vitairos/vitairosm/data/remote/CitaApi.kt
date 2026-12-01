package cl.vitairos.vitairosm.data.remote

import cl.vitairos.vitairosm.data.local.Appointment
import retrofit2.http.*

interface CitaApi {

    @GET("api/citas")
    suspend fun listar(): List<Appointment>

    @GET("api/citas/{id}")
    suspend fun buscar(
        @Path("id") id: Long
    ): Appointment

    @POST("api/citas")
    suspend fun crear(
        @Body cita: Appointment
    ): Appointment

    @PUT("api/citas/{id}")
    suspend fun actualizar(
        @Path("id") id: Long,
        @Body cita: Appointment
    ): Appointment

    @DELETE("api/citas/{id}")
    suspend fun eliminar(
        @Path("id") id: Long
    )
}