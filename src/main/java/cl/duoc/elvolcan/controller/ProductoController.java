package cl.duoc.elvolcan.controller;

import cl.duoc.elvolcan.model.Producto;
import cl.duoc.elvolcan.service.ProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Productos", description = "Catálogo de productos. Lectura pública; crear, editar y eliminar solo ADMIN")
@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoService productoService;

    @Operation(
            summary = "Listar todos los productos",
            description = "Endpoint público (no requiere token). Devuelve el catálogo completo almacenado en MySQL."
    )
    @GetMapping
    public ResponseEntity<List<Producto>> obtenerTodos() {
        return ResponseEntity.ok(productoService.obtenerTodos());
    }

    @Operation(
            summary = "Buscar un producto por ID",
            description = "Endpoint público (no requiere token). Devuelve 404 si el producto no existe."
    )
    @GetMapping("/{id}")
    public ResponseEntity<Producto> buscarPorId(@PathVariable Long id) {
        return productoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(
            summary = "Crear un producto",
            description = "Requiere rol ADMIN. Un USER recibe 403 Forbidden y un visitante sin token recibe 401."
    )
    @PostMapping
    public ResponseEntity<Producto> guardar(@RequestBody Producto producto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productoService.guardar(producto));
    }

    @Operation(
            summary = "Actualizar un producto",
            description = "Requiere rol ADMIN. Reemplaza los datos del producto indicado por ID. Devuelve 404 si no existe."
    )
    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizar(@PathVariable Long id, @RequestBody Producto producto) {
        return productoService.actualizar(id, producto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(
            summary = "Eliminar un producto",
            description = "Requiere rol ADMIN. Elimina el producto de MySQL. Devuelve 204 si se eliminó o 404 si no existe."
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPorId(@PathVariable Long id) {
        if (productoService.eliminarPorId(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
