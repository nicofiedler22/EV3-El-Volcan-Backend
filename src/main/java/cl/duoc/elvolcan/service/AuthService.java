package cl.duoc.elvolcan.service;

import cl.duoc.elvolcan.dto.RegistroRequest;
import cl.duoc.elvolcan.model.Cliente;
import cl.duoc.elvolcan.model.Usuario;
import cl.duoc.elvolcan.repository.ClienteRepository;
import cl.duoc.elvolcan.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final ClienteRepository clienteRepository;
    private final PasswordEncoder passwordEncoder;

    /**
     * Valida usuario + contraseña (BCrypt). Si se envía correo, también debe coincidir.
     */
    public Optional<Usuario> autenticar(String username, String password, String correo) {
        if (username == null || password == null) {
            return Optional.empty();
        }
        return usuarioRepository.findByUsernameIgnoreCase(username.trim())
                .filter(u -> passwordEncoder.matches(password, u.getPassword()))
                .filter(u -> correo == null || correo.isBlank() || u.getEmail().equalsIgnoreCase(correo.trim()));
    }

    public boolean existeUsername(String username) {
        return usuarioRepository.existsByUsernameIgnoreCase(username.trim());
    }

    public boolean existeEmail(String email) {
        return usuarioRepository.existsByEmailIgnoreCase(email.trim())
                || clienteRepository.existsByEmailIgnoreCase(email.trim());
    }

    /**
     * Registro público: crea el Cliente y su Usuario (siempre con rol USER) en una sola transacción.
     */
    @Transactional
    public Usuario registrar(RegistroRequest datos) {
        Cliente cliente = new Cliente();
        cliente.setNombre(datos.nombre().trim());
        cliente.setApellido(datos.apellido().trim());
        cliente.setEmail(datos.email().trim().toLowerCase());
        cliente.setTelefono(datos.telefono());
        cliente.setDireccion(datos.direccion());
        cliente.setTipoConsumo(datos.tipoConsumo());
        cliente.setHorarioEntrega(datos.horarioEntrega());
        cliente.setTipoValvula(datos.tipoValvula());
        cliente.setTieneEnvase(datos.tieneEnvase());
        Cliente clienteGuardado = clienteRepository.save(cliente);

        Usuario usuario = new Usuario();
        usuario.setUsername(datos.username().trim());
        usuario.setEmail(datos.email().trim().toLowerCase());
        usuario.setPassword(passwordEncoder.encode(datos.password()));
        usuario.setRol("USER");
        usuario.setIdCliente(clienteGuardado.getId());
        return usuarioRepository.save(usuario);
    }

    public Optional<Cliente> buscarCliente(Long idCliente) {
        return idCliente == null ? Optional.empty() : clienteRepository.findById(idCliente);
    }
}
