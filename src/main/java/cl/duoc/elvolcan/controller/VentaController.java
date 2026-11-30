package cl.duoc.elvolcan.controller;

import cl.duoc.elvolcan.model.Venta;
import cl.duoc.elvolcan.security.UsuarioAutenticado;
import cl.duoc.elvolcan.service.VentaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Ventas", description = "Compras de los clientes. USER: registra y consulta sus compras. ADMIN: acceso total")
@RestController
@RequestMapping("/api/ventas")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class VentaController {

    private final VentaService ventaService;

    @Operation(
            summary = "Listar ventas",
            description = "Requiere estar autenticado. ADMIN obtiene todas las ventas; "
                    + "un USER obtiene únicamente las ventas de su propio cliente."
    )
    @GetMapping
    public ResponseEntity<List<Venta>> obtenerTodos(Authentication authentication) {
        UsuarioAutenticado usuario = (UsuarioAutenticado) authentication.getPrincipal();
        if (usuario.esAdmin()) {
            return ResponseEntity.ok(ventaService.obtenerTodos());
        }
        return ResponseEntity.ok(ventaService.obtenerPorCliente(usuario.idCliente()));
    }

    @Operation(
            summary = "Buscar una venta por ID",
            description = "Requiere estar autenticado. ADMIN puede ver cualquier venta; "
                    + "un USER solo puede ver sus propias ventas (si no, 403)."
    )
    @GetMapping("/{id}")
    public ResponseEntity<Venta> buscarPorId(@PathVariable Long id, Authentication authentication) {
        UsuarioAutenticado usuario = (UsuarioAutenticado) authentication.getPrincipal();
        return ventaService.buscarPorId(id)
                .map(venta -> {
                    if (!usuario.esAdmin() && !venta.getIdCliente().equals(usuario.idCliente())) {
                        return ResponseEntity.status(HttpStatus.FORBIDDEN).<Venta>build();
                    }
                    return ResponseEntity.ok(venta);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(
            summary = "Registrar una venta (compra)",
            description = "Requiere rol USER o ADMIN. Para un USER el servidor asigna el cliente desde su token, "
                    + "fija la fecha actual y el estado PAGADO. ADMIN puede registrar la venta tal como la envía. "
                    + "Un visitante sin token recibe 401."
    )
    @PostMapping
    public ResponseEntity<Venta> guardar(@RequestBody Venta venta, Authentication authentication) {
        UsuarioAutenticado usuario = (UsuarioAutenticado) authentication.getPrincipal();
        if (usuario.esAdmin()) {
            return ResponseEntity.status(HttpStatus.CREATED).body(ventaService.guardar(venta));
        }
        if (usuario.idCliente() == null) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(ventaService.registrarCompra(venta, usuario.idCliente()));
    }

    @Operation(
            summary = "Actualizar una venta",
            description = "Requiere rol ADMIN (por ejemplo, para cambiar el estado del pedido). Un USER recibe 403 Forbidden."
    )
    @PutMapping("/{id}")
    public ResponseEntity<Venta> actualizar(@PathVariable Long id, @RequestBody Venta venta) {
        return ventaService.actualizar(id, venta)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(
            summary = "Eliminar una venta",
            description = "Requiere rol ADMIN. Un USER recibe 403 Forbidden. Devuelve 204 si se eliminó o 404 si no existe."
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPorId(@PathVariable Long id) {
        if (ventaService.eliminarPorId(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
