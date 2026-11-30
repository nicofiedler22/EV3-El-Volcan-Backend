package cl.duoc.elvolcan.controller;

import cl.duoc.elvolcan.model.Cliente;
import cl.duoc.elvolcan.security.UsuarioAutenticado;
import cl.duoc.elvolcan.service.ClienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Clientes", description = "Gestión de clientes. ADMIN: acceso total. USER: solo puede consultar sus propios datos")
@RestController
@RequestMapping("/api/clientes")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;

    @Operation(
            summary = "Listar todos los clientes",
            description = "Requiere rol ADMIN. Un USER recibe 403 Forbidden."
    )
    @GetMapping
    public ResponseEntity<List<Cliente>> obtenerTodos() {
        return ResponseEntity.ok(clienteService.obtenerTodos());
    }

    @Operation(
            summary = "Buscar un cliente por ID",
            description = "Requiere estar autenticado. ADMIN puede consultar cualquier cliente; "
                    + "un USER solo puede consultar el cliente asociado a su propia cuenta (si no, 403)."
    )
    @GetMapping("/{id}")
    public ResponseEntity<Cliente> buscarPorId(@PathVariable Long id, Authentication authentication) {
        UsuarioAutenticado usuario = (UsuarioAutenticado) authentication.getPrincipal();
        if (!usuario.esAdmin() && !id.equals(usuario.idCliente())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        return clienteService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(
            summary = "Crear un cliente",
            description = "Requiere rol ADMIN. Los clientes que se registran solos usan POST /api/auth/register."
    )
    @PostMapping
    public ResponseEntity<Cliente> guardar(@RequestBody Cliente cliente) {
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteService.guardar(cliente));
    }

    @Operation(
            summary = "Actualizar un cliente",
            description = "Requiere estar autenticado. ADMIN puede actualizar cualquier cliente; "
                    + "un USER solo puede actualizar los datos de su propia cuenta (si no, 403)."
    )
    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizar(@PathVariable Long id,
                                              @RequestBody Cliente cliente,
                                              Authentication authentication) {
        UsuarioAutenticado usuario = (UsuarioAutenticado) authentication.getPrincipal();
        if (!usuario.esAdmin() && !id.equals(usuario.idCliente())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        return clienteService.actualizar(id, cliente)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(
            summary = "Eliminar un cliente",
            description = "Requiere rol ADMIN. Un USER recibe 403 Forbidden. Devuelve 204 si se eliminó o 404 si no existe."
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPorId(@PathVariable Long id) {
        if (clienteService.eliminarPorId(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
