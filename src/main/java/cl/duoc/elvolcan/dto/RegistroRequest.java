package cl.duoc.elvolcan.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public record RegistroRequest(
        @Schema(description = "Nombre del cliente", example = "Juan")
        String nombre,

        @Schema(description = "Apellido del cliente", example = "Pérez")
        String apellido,

        @Schema(description = "Nombre de usuario para iniciar sesión", example = "juanperez")
        String username,

        @Schema(description = "Correo electrónico (único)", example = "juan.perez@gmail.com")
        String email,

        @Schema(description = "Contraseña (mínimo 6 caracteres). Se guarda cifrada con BCrypt", example = "clave123")
        String password,

        @Schema(description = "Teléfono de contacto (opcional)", example = "+56912345678")
        String telefono,

        @Schema(description = "Dirección de despacho", example = "Av. Libertad 123, Chillán")
        String direccion,

        @Schema(description = "Tipo de consumo (opcional)", example = "Residencial (Hogar)")
        String tipoConsumo,

        @Schema(description = "Horario preferente de entrega", example = "Mañana (09:00 - 13:00)")
        String horarioEntrega,

        @Schema(description = "Tipo de válvula del cilindro", example = "Válvula Tradicional (Clip)")
        String tipoValvula,

        @Schema(description = "Condición de envase para intercambio", example = "Sí, tengo envase para intercambio")
        String tieneEnvase
) {}