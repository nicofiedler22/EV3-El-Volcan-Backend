package cl.duoc.elvolcan.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "clientes")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 60)
    private String nombre;

    @Column(nullable = false, length = 60)
    private String apellido;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(length = 20)
    private String telefono;

    @Column(length = 200)
    private String direccion;

    @Column(name = "tipo_consumo", length = 50)
    private String tipoConsumo;

    @Column(name = "horario_entrega", length = 60)
    private String horarioEntrega;

    @Column(name = "tipo_valvula", length = 80)
    private String tipoValvula;

    @Column(name = "tiene_envase", length = 80)
    private String tieneEnvase;

    // Constructor de 7 argumentos para mantener compatibilidad con ClienteServiceTest
    public Cliente(Long id, String nombre, String apellido, String email,
                   String telefono, String direccion, String tipoConsumo) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.telefono = telefono;
        this.direccion = direccion;
        this.tipoConsumo = tipoConsumo;
    }
}