package cl.vitairos.usuario.controller;

import cl.vitairos.usuario.model.Usuario;
import cl.vitairos.usuario.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @PostMapping("/registro")
    public ResponseEntity<?> registrar(
            @RequestBody Map<String, String> datos) {

        String nombre = datos.get("nombre");
        String correo = datos.get("correo");
        String password = datos.get("password");

        if (nombre == null || nombre.isBlank()
                || correo == null || correo.isBlank()
                || password == null || password.isBlank()) {

            return ResponseEntity.badRequest()
                    .body(Map.of("mensaje", "Completa todos los campos"));
        }

        try {
            Usuario usuario = service.registrar(nombre, correo, password);

            return ResponseEntity.status(201)
                    .body(respuestaUsuario(usuario));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("mensaje", e.getMessage()));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody Map<String, String> datos) {

        String correo = datos.get("correo");
        String password = datos.get("password");

        if (correo == null || correo.isBlank()
                || password == null || password.isBlank()) {

            return ResponseEntity.badRequest()
                    .body(Map.of("mensaje", "Completa todos los campos"));
        }

        Optional<Usuario> usuario = service.login(correo, password);

        if (usuario.isPresent()) {
            return ResponseEntity.ok(respuestaUsuario(usuario.get()));
        }

        return ResponseEntity.status(401)
                .body(Map.of("mensaje", "Credenciales incorrectas"));
    }

    private Map<String, Object> respuestaUsuario(Usuario usuario) {
        return Map.of(
                "id", usuario.getId(),
                "nombre", usuario.getNombre(),
                "correo", usuario.getCorreo()
        );
    }
}