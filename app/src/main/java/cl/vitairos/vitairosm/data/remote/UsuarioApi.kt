package cl.vitairos.vitairosm.data.remote

import retrofit2.http.Body
import retrofit2.http.POST

data class LoginRequest(
    val correo: String,
    val password: String
)

data class UsuarioResponse(
    val id: Long,
    val nombre: String,
    val correo: String
)

interface UsuarioApi {

    @POST("api/usuarios/login")
    suspend fun login(
        @Body datos: LoginRequest
    ): UsuarioResponse
}