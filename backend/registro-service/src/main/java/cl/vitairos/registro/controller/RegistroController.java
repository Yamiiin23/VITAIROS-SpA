package cl.vitairos.registro.controller;

import cl.vitairos.registro.model.Registro;
import cl.vitairos.registro.service.RegistroService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/registros")
public class RegistroController {

    private final RegistroService service;

    public RegistroController(RegistroService service) {
        this.service = service;
    }

    @GetMapping
    public List<Registro> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Registro> buscarPorId(@PathVariable Long id) {

        return ResponseEntity.of(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Registro> crear(@RequestBody Registro registro) {

        if (!esValido(registro)) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.status(201)
                .body(service.crear(registro));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Registro> actualizar(
            @PathVariable Long id,
            @RequestBody Registro registro) {

        if (!esValido(registro)) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.of(service.actualizar(id, registro));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        if (service.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }

    private boolean esValido(Registro registro) {
        return registro.getMood() >= 1
                && registro.getMood() <= 5
                && registro.getDomain() != null
                && !registro.getDomain().isBlank();
    }
}