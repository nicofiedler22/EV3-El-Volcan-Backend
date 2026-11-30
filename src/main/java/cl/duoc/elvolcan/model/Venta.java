package cl.duoc.elvolcan.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "ventas")
public class Venta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "id_cliente", nullable = false)
    private Long idCliente;

    private LocalDateTime fecha = LocalDateTime.now();

    @Column(nullable = false)
    private Integer total;

    @Column(length = 50)
    private String estado = "PENDIENTE";

    @Column(name = "direccion_despacho", nullable = false, length = 200)
    private String direccionDespacho;

    // Resumen de los productos comprados (ej: "2 x Balón Gasco 15 KG, 1 x Regulador")
    @Column(length = 1000)
    private String detalle;

    // Constructor sin "detalle": mantiene compatibilidad con el código y las pruebas existentes
    public Venta(Long id, Long idCliente, LocalDateTime fecha, Integer total, String estado, String direccionDespacho) {
        this.id = id;
        this.idCliente = idCliente;
        this.fecha = fecha;
        this.total = total;
        this.estado = estado;
        this.direccionDespacho = direccionDespacho;
    }
}