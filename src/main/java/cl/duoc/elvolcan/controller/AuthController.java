package cl.duoc.elvolcan.controller;

import cl.duoc.elvolcan.dto.LoginRequest;
import cl.duoc.elvolcan.dto.RegistroRequest;
import cl.duoc.elvolcan.model.Cliente;
import cl.duoc.elvolcan.model.Usuario;
import cl.duoc.elvolcan.security.JwtUtil;
import cl.duoc.elvolcan.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.Map;

@Tag(name = "Autenticación", description = "Inicio de sesión (JWT con rol) y registro público de clientes")
@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class AuthController {

    private final JwtUtil jwtUtil;
    private final AuthService authService;

    @Operation(
            summary = "Iniciar sesión",
            description = "Endpoint público. Valida usuario y contraseña contra la tabla usuarios de MySQL (BCrypt) y "
                    + "devuelve un token JWT que incluye el rol (USER o ADMIN). "
                    + "Usuarios precargados: admin / admin123 (ADMIN) y cliente / cliente123 (USER). "
                    + "El token se envía luego en el header Authorization: Bearer <token>."
    )
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest credenciales) {
        return authService.autenticar(credenciales.username(), credenciales.password(), credenciales.correo())
                .<ResponseEntity<?>>map(usuario -> {
                    String token = jwtUtil.generarToken(usuario.getUsername(), usuario.getRol(), usuario.getIdCliente());
                    return ResponseEntity.ok(construirRespuestaLogin(usuario, token));
                })
                .orElseGet(() -> ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(Map.of("error", "Credenciales inválidas")));
    }

    @Operation(
            summary = "Registrar un nuevo cliente",
            description = "Endpoint público. Crea el cliente y su usuario en MySQL con rol USER (la contraseña se guarda "
                    + "cifrada con BCrypt). Responde 409 si el nombre de usuario o el correo ya existen. "
                    + "Luego se puede iniciar sesión con las mismas credenciales."
    )
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegistroRequest datos) {
        String error = validarRegistro(datos);
        if (error != null) {
            return ResponseEntity.badRequest().body(Map.of("error", error));
        }
        if (authService.existeUsername(datos.username())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("error", "El nombre de usuario ya está registrado"));
        }
        if (authService.existeEmail(datos.email())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("error", "El correo electrónico ya está registrado"));
        }

        Usuario creado = authService.registrar(datos);

        Map<String, Object> respuesta = new LinkedHashMap<>();
        respuesta.put("mensaje", "Cliente registrado correctamente");
        respuesta.put("usuario", creado.getUsername());
        respuesta.put("correo", creado.getEmail());
        respuesta.put("rol", creado.getRol());
        respuesta.put("idCliente", creado.getIdCliente());
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    private Map<String, Object> construirRespuestaLogin(Usuario usuario, String token) {
        Cliente cliente = authService.buscarCliente(usuario.getIdCliente()).orElse(null);

        Map<String, Object> respuesta = new LinkedHashMap<>();
        respuesta.put("token", token);
        respuesta.put("tipo", "Bearer");
        respuesta.put("usuario", usuario.getUsername());
        respuesta.put("correo", usuario.getEmail());
        respuesta.put("rol", usuario.getRol());
        respuesta.put("idCliente", usuario.getIdCliente());
        respuesta.put("nombre", cliente != null ? cliente.getNombre() + " " + cliente.getApellido() : usuario.getUsername());
        respuesta.put("direccion", cliente != null ? cliente.getDireccion() : null);
        respuesta.put("tipoConsumo", cliente != null ? cliente.getTipoConsumo() : null);
        respuesta.put("horarioEntrega", cliente != null ? cliente.getHorarioEntrega() : null);
        respuesta.put("tipoValvula", cliente != null ? cliente.getTipoValvula() : null);
        respuesta.put("tieneEnvase", cliente != null ? cliente.getTieneEnvase() : null);
        return respuesta;
    }

    private String validarRegistro(RegistroRequest d) {
        if (d == null) return "Datos de registro requeridos";
        if (vacio(d.nombre())) return "El nombre es obligatorio";
        if (vacio(d.apellido())) return "El apellido es obligatorio";
        if (vacio(d.username())) return "El nombre de usuario es obligatorio";
        if (vacio(d.email()) || !d.email().trim().matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            return "El correo electrónico no es válido";
        }
        if (vacio(d.password()) || d.password().length() < 6) {
            return "La contraseña debe tener al menos 6 caracteres";
        }
        if (vacio(d.direccion())) return "La dirección es obligatoria";
        return null;
    }

    private boolean vacio(String valor) {
        return valor == null || valor.isBlank();
    }
}
