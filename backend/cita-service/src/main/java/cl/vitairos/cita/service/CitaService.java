package cl.vitairos.cita.service;

import cl.vitairos.cita.model.Cita;
import cl.vitairos.cita.repository.CitaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CitaService {

    private final CitaRepository repository;

    public CitaService(CitaRepository repository) {
        this.repository = repository;
    }

    public List<Cita> listar() {
        return repository.findAll();
    }

    public Optional<Cita> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Cita crear(Cita cita) {
        cita.setId(null);
        cita.setStatus("Programada");
        cita.setCreatedAt(System.currentTimeMillis());

        return repository.save(cita);
    }

    public Optional<Cita> actualizar(Long id, Cita datos) {

        return repository.findById(id).map(cita -> {

            cita.setProfessional(datos.getProfessional());
            cita.setSpecialty(datos.getSpecialty());
            cita.setDateLabel(datos.getDateLabel());
            cita.setTimeLabel(datos.getTimeLabel());
            cita.setModality(datos.getModality());
            cita.setReason(datos.getReason());
            cita.setStatus(datos.getStatus());

            return repository.save(cita);
        });
    }

    public boolean eliminar(Long id) {

        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }

        return false;
    }
}