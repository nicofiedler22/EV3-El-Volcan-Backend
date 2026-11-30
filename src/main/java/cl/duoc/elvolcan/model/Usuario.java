package cl.duoc.elvolcan.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String username;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    // Contraseña cifrada con BCrypt
    @Column(nullable = false, length = 100)
    private String password;

    // Valores posibles: "USER" o "ADMIN"
    @Column(nullable = false, length = 20)
    private String rol;

    // Cliente asociado (null para el administrador)
    @Column(name = "id_cliente")
    private Long idCliente;
}
