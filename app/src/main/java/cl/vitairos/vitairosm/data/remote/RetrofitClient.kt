package cl.vitairos.vitairosm.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    val usuarios: UsuarioApi =
        crearRetrofit("http://10.0.2.2:8081/")
            .create(UsuarioApi::class.java)

    val registros: RegistroApi =
        crearRetrofit("http://10.0.2.2:8082/")
            .create(RegistroApi::class.java)

    val citas: CitaApi =
        crearRetrofit("http://10.0.2.2:8083/")
            .create(CitaApi::class.java)

    val frases: FraseApi =
        crearRetrofit("https://dummyjson.com/")
            .create(FraseApi::class.java)

    private fun crearRetrofit(url: String): Retrofit {
        return Retrofit.Builder()
            .baseUrl(url)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
}