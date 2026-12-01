package cl.vitairos.vitairosm.data.repository

import cl.vitairos.vitairosm.data.local.*
import cl.vitairos.vitairosm.data.remote.*
import io.mockk.*
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.Assert.assertEquals

class VitairosRepositoryTest {

    private lateinit var repo: VitairosRepository

    private val registroApi = mockk<RegistroApi>(relaxed = true)
    private val citaApi = mockk<CitaApi>(relaxed = true)
    private val dao = mockk<VitairosDao>(relaxed = true)

    private val registro = MoodEntry(
        id = 1L,
        mood = 3,
        domain = "Academico / Laboral",
        note = "Prueba",
        createdAt = 1000L
    )

    private val cita = Appointment(
        id = 1L,
        professional = "Dra. Sofia Morales",
        specialty = "Psicologia clinica",
        dateLabel = "Proxima semana",
        timeLabel = "11:30",
        modality = "Videollamada",
        reason = "Prueba",
        status = AppointmentStatus.SCHEDULED,
        createdAt = 1000L
    )

    @Before
    fun preparar() {
        mockkObject(RetrofitClient)

        every { RetrofitClient.registros } returns registroApi
        every { RetrofitClient.citas } returns citaApi

        coEvery { registroApi.listar() } returns listOf(registro)
        coEvery { citaApi.listar() } returns listOf(cita)

        repo = VitairosRepository(dao)
    }

    @After
    fun limpiar() {
        unmockkObject(RetrofitClient)
    }

    @Test
    fun consultarRegistros() = runTest {
        repo.cargarRegistros()

        assertEquals(listOf(registro), repo.moods.value)
    }

    @Test
    fun crearRegistro() = runTest {
        repo.addMood(registro)

        coVerify(exactly = 1) {
            registroApi.crear(registro)
        }
    }

    @Test
    fun actualizarRegistro() = runTest {
        repo.updateMood(registro)

        coVerify(exactly = 1) {
            registroApi.actualizar(1L, registro)
        }
    }

    @Test
    fun eliminarRegistro() = runTest {
        repo.deleteMood(registro)

        coVerify(exactly = 1) {
            registroApi.eliminar(1L)
        }
    }

    @Test
    fun consultarCitas() = runTest {
        repo.cargarCitas()

        assertEquals(listOf(cita), repo.appointments.value)
    }

    @Test
    fun crearCita() = runTest {
        repo.addAppointment(cita)

        coVerify(exactly = 1) {
            citaApi.crear(cita)
        }
    }

    @Test
    fun cancelarCita() = runTest {
        coEvery { citaApi.buscar(1L) } returns cita

        repo.cancelAppointment(1L)

        coVerify(exactly = 1) {
            citaApi.actualizar(
                1L,
                cita.copy(status = AppointmentStatus.CANCELLED)
            )
        }
    }

    @Test
    fun eliminarCita() = runTest {
        repo.deleteAppointment(1L)

        coVerify(exactly = 1) {
            citaApi.eliminar(1L)
        }
    }

    @Test
    fun cargarDatosIniciales() = runTest {
        repo.seedIfEmpty()

        assertEquals(listOf(registro), repo.moods.value)
        assertEquals(listOf(cita), repo.appointments.value)
    }
}