package cl.duoc.elvolcan.service;

import cl.duoc.elvolcan.model.Cliente;
import cl.duoc.elvolcan.repository.ClienteRepository;
import net.datafaker.Faker;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Locale;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClienteServiceTest {

    @Mock
    private ClienteRepository clienteRepository;

    @InjectMocks
    private ClienteService clienteService;

    private Faker faker;
    private Cliente clientePrueba;

    @BeforeEach
    void setUp() {
        faker = new Faker(new Locale("es", "CL"));
        clientePrueba = new Cliente(
                1L,
                faker.name().firstName(),
                faker.name().lastName(),
                faker.internet().emailAddress(),
                faker.phoneNumber().cellPhone(),
                faker.address().fullAddress(),
                "Minorista"
        );
    }

    @Test
    void testObtenerTodos() {
        when(clienteRepository.findAll()).thenReturn(List.of(clientePrueba));

        List<Cliente> resultado = clienteService.obtenerTodos();

        assertFalse(resultado.isEmpty());
        assertEquals(1, resultado.size());
        assertEquals(clientePrueba.getEmail(), resultado.get(0).getEmail());
        verify(clienteRepository, times(1)).findAll();
    }

    @Test
    void testBuscarPorId() {
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(clientePrueba));

        Optional<Cliente> encontrado = clienteService.buscarPorId(1L);

        assertTrue(encontrado.isPresent());
        assertEquals(clientePrueba.getNombre(), encontrado.get().getNombre());
    }

    @Test
    void testGuardarCliente() {
        when(clienteRepository.save(any(Cliente.class))).thenReturn(clientePrueba);

        Cliente guardado = clienteService.guardar(clientePrueba);

        assertNotNull(guardado);
        assertEquals(clientePrueba.getEmail(), guardado.getEmail());
        verify(clienteRepository, times(1)).save(clientePrueba);
    }

    @Test
    void testEliminarPorId() {
        when(clienteRepository.existsById(1L)).thenReturn(true);
        doNothing().when(clienteRepository).deleteById(1L);

        boolean eliminado = clienteService.eliminarPorId(1L);

        assertTrue(eliminado);
        verify(clienteRepository, times(1)).deleteById(1L);
    }
}