package cl.vitairos.registro.service;

import cl.vitairos.registro.model.Registro;
import cl.vitairos.registro.repository.RegistroRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RegistroService {

    private final RegistroRepository repository;

    public RegistroService(RegistroRepository repository) {
        this.repository = repository;
    }

    public List<Registro> listar() {
        return repository.findAll();
    }

    public Optional<Registro> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Registro crear(Registro registro) {
        registro.setId(null);
        registro.setCreatedAt(System.currentTimeMillis());
        return repository.save(registro);
    }

    public Optional<Registro> actualizar(Long id, Registro datos) {

        return repository.findById(id).map(registro -> {

            registro.setMood(datos.getMood());
            registro.setDomain(datos.getDomain());
            registro.setNote(datos.getNote());

            return repository.save(registro);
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