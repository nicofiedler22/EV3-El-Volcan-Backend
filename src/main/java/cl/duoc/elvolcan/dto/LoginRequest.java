package cl.duoc.elvolcan.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public record LoginRequest(
        @Schema(description = "Nombre de usuario", example = "admin")
        String username,

        @Schema(description = "Contraseña de acceso", example = "admin123")
        String password,

        @Schema(description = "Correo del usuario (opcional). Si se envía, debe coincidir con el correo registrado", example = "admin@duocuc.cl")
        String correo
) {}
