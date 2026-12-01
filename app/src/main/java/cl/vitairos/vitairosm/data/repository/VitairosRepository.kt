package cl.vitairos.vitairosm.data.repository

import cl.vitairos.vitairosm.data.local.Appointment
import cl.vitairos.vitairosm.data.local.AppointmentStatus
import cl.vitairos.vitairosm.data.local.MoodEntry
import cl.vitairos.vitairosm.data.local.VitairosDao
import cl.vitairos.vitairosm.data.remote.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class VitairosRepository(private val dao: VitairosDao) {

    private val _moods = MutableStateFlow<List<MoodEntry>>(emptyList())
    val moods = _moods.asStateFlow()

    private val _appointments =
        MutableStateFlow<List<Appointment>>(emptyList())

    val appointments = _appointments.asStateFlow()

    suspend fun cargarRegistros() {
        _moods.value = RetrofitClient.registros.listar()
            .sortedByDescending { it.createdAt }
    }

    suspend fun cargarCitas() {
        _appointments.value = RetrofitClient.citas.listar()
            .sortedByDescending { it.createdAt }
    }

    suspend fun addMood(entry: MoodEntry) {
        RetrofitClient.registros.crear(entry)
        cargarRegistros()
    }

    suspend fun updateMood(entry: MoodEntry) {
        RetrofitClient.registros.actualizar(entry.id, entry)
        cargarRegistros()
    }

    suspend fun deleteMood(entry: MoodEntry) {
        RetrofitClient.registros.eliminar(entry.id)
        cargarRegistros()
    }

    suspend fun addAppointment(a: Appointment) {
        RetrofitClient.citas.crear(a)
        cargarCitas()
    }

    suspend fun cancelAppointment(id: Long) {
        val cita = RetrofitClient.citas.buscar(id)

        RetrofitClient.citas.actualizar(
            id,
            cita.copy(status = AppointmentStatus.CANCELLED)
        )

        cargarCitas()
    }

    suspend fun deleteAppointment(id: Long) {
        RetrofitClient.citas.eliminar(id)
        cargarCitas()
    }

    suspend fun seedIfEmpty() {
        cargarRegistros()
        cargarCitas()
    }
}