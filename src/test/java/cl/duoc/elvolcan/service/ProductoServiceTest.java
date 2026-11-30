package cl.duoc.elvolcan.service;

import cl.duoc.elvolcan.model.Producto;
import cl.duoc.elvolcan.repository.ProductoRepository;
import net.datafaker.Faker;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductoServiceTest {

    @Mock
    private ProductoRepository productoRepository;

    @InjectMocks
    private ProductoService productoService;

    private Faker faker;
    private Producto productoPrueba;

    @BeforeEach
    void setUp() {
        faker = new Faker();
        productoPrueba = new Producto(
                1L,
                faker.commerce().productName(),
                faker.company().name(),
                faker.number().numberBetween(5000, 150000),
                faker.number().numberBetween(1, 50),
                faker.commerce().department(),
                true
        );
    }

    @Test
    void testObtenerTodos() {
        when(productoRepository.findAll()).thenReturn(List.of(productoPrueba));

        List<Producto> resultado = productoService.obtenerTodos();

        assertEquals(1, resultado.size());
        assertEquals(productoPrueba.getNombre(), resultado.get(0).getNombre());
    }

    @Test
    void testBuscarPorId() {
        when(productoRepository.findById(1L)).thenReturn(Optional.of(productoPrueba));

        Optional<Producto> encontrado = productoService.buscarPorId(1L);

        assertTrue(encontrado.isPresent());
        assertEquals(productoPrueba.getPrecio(), encontrado.get().getPrecio());
    }

    @Test
    void testGuardarProducto() {
        when(productoRepository.save(any(Producto.class))).thenReturn(productoPrueba);

        Producto guardado = productoService.guardar(productoPrueba);

        assertNotNull(guardado);
        assertTrue(guardado.getActivo());
    }

    @Test
    void testActualizarProducto() {
        Producto datosNuevos = new Producto(
                1L, "Producto Actualizado", "Marca X", 45000, 20, "Cocina", true
        );
        when(productoRepository.findById(1L)).thenReturn(Optional.of(productoPrueba));
        when(productoRepository.save(any(Producto.class))).thenReturn(datosNuevos);

        Optional<Producto> actualizado = productoService.actualizar(1L, datosNuevos);

        assertTrue(actualizado.isPresent());
        assertEquals("Producto Actualizado", actualizado.get().getNombre());
        assertEquals(45000, actualizado.get().getPrecio());
    }
}