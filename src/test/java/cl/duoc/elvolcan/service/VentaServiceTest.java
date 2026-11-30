package cl.duoc.elvolcan.service;

import cl.duoc.elvolcan.model.Venta;
import cl.duoc.elvolcan.repository.VentaRepository;
import net.datafaker.Faker;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VentaServiceTest {

    @Mock
    private VentaRepository ventaRepository;

    @InjectMocks
    private VentaService ventaService;

    private Faker faker;
    private Venta ventaPrueba;

    @BeforeEach
    void setUp() {
        faker = new Faker(new Locale("es", "CL"));
        ventaPrueba = new Venta(
                1L,
                faker.number().numberBetween(1L, 100L),
                LocalDateTime.now(),
                faker.number().numberBetween(10000, 300000),
                "PAGADO",
                faker.address().fullAddress()
        );
    }

    @Test
    void testObtenerTodos() {
        when(ventaRepository.findAll()).thenReturn(List.of(ventaPrueba));

        List<Venta> resultado = ventaService.obtenerTodos();

        assertEquals(1, resultado.size());
        assertEquals("PAGADO", resultado.get(0).getEstado());
    }

    @Test
    void testBuscarPorId() {
        when(ventaRepository.findById(1L)).thenReturn(Optional.of(ventaPrueba));

        Optional<Venta> encontrada = ventaService.buscarPorId(1L);

        assertTrue(encontrada.isPresent());
        assertEquals(ventaPrueba.getTotal(), encontrada.get().getTotal());
    }

    @Test
    void testGuardarVenta() {
        when(ventaRepository.save(any(Venta.class))).thenReturn(ventaPrueba);

        Venta guardada = ventaService.guardar(ventaPrueba);

        assertNotNull(guardada);
        assertEquals(ventaPrueba.getDireccionDespacho(), guardada.getDireccionDespacho());
    }

    @Test
    void testEliminarPorIdNoExistente() {
        when(ventaRepository.existsById(99L)).thenReturn(false);

        boolean eliminado = ventaService.eliminarPorId(99L);

        assertFalse(eliminado);
        verify(ventaRepository, never()).deleteById(any());
    }
}