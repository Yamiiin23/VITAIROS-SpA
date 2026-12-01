package cl.vitairos.usuario.service;

import cl.vitairos.usuario.model.Usuario;
import cl.vitairos.usuario.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    private final BCryptPasswordEncoder encoder =
            new BCryptPasswordEncoder();

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public Usuario registrar(String nombre, String correo, String password) {

        if (repository.existsByCorreo(correo)) {
            throw new IllegalArgumentException("El correo ya existe");
        }

        Usuario usuario = new Usuario();

        usuario.setNombre(nombre);
        usuario.setCorreo(correo);
        usuario.setPasswordHash(encoder.encode(password));

        return repository.save(usuario);
    }

    public Optional<Usuario> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Optional<Usuario> login(String correo, String password) {

        Optional<Usuario> usuario = repository.findByCorreo(correo);

        if (usuario.isPresent()) {

            if (encoder.matches(password, usuario.get().getPasswordHash())) {
                return usuario;
            }
        }

        return Optional.empty();
    }
}