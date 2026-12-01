package cl.vitairos.cita.controller;

import cl.vitairos.cita.model.Cita;
import cl.vitairos.cita.service.CitaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/citas")
public class CitaController {

    private final CitaService service;

    public CitaController(CitaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Cita> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cita> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.of(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Cita> crear(@RequestBody Cita cita) {

        if (!esValida(cita)) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.status(201)
                .body(service.crear(cita));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cita> actualizar(
            @PathVariable Long id,
            @RequestBody Cita cita) {

        if (!esValida(cita)) {
            return ResponseEntity.badRequest().build();
        }

        if (!"Programada".equals(cita.getStatus())
                && !"Realizada".equals(cita.getStatus())
                && !"Cancelada".equals(cita.getStatus())) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.of(service.actualizar(id, cita));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        if (service.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }

    private boolean esValida(Cita cita) {
        return tieneTexto(cita.getProfessional())
                && tieneTexto(cita.getSpecialty())
                && tieneTexto(cita.getDateLabel())
                && tieneTexto(cita.getTimeLabel())
                && tieneTexto(cita.getModality());
    }

    private boolean tieneTexto(String texto) {
        return texto != null && !texto.isBlank();
    }
}