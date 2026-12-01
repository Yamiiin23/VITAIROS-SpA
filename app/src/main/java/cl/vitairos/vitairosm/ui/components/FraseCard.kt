package cl.vitairos.vitairosm.ui.components

import androidx.compose.material3.*
import androidx.compose.runtime.*
import cl.vitairos.vitairosm.data.remote.FraseResponse
import cl.vitairos.vitairosm.data.remote.RetrofitClient
import kotlinx.coroutines.CancellationException

@Composable
fun FraseCard() {

    var frase by remember {
        mutableStateOf<FraseResponse?>(null)
    }

    var error by remember { mutableStateOf(false) }
    var intento by remember { mutableStateOf(0) }

    LaunchedEffect(intento) {
        error = false
        frase = null

        try {
            frase = RetrofitClient.frases.obtenerFrase()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            error = true
        }
    }

    SoftCard {

        Text(
            "FRASE INSPIRADORA",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.primary
        )

        when {
            error -> Text("No se pudo cargar la frase.")

            frase == null -> CircularProgressIndicator()

            else -> {
                Text(frase!!.quote)
                Text("- ${frase!!.author}")
            }
        }

        TextButton(onClick = { intento++ }) {
            Text("Otra frase")
        }
    }
}