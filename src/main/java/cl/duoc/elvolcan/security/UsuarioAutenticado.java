package cl.duoc.elvolcan.security;

/**
 * Datos del usuario autenticado que se extraen del token JWT en cada petición.
 * Se guarda como "principal" en el SecurityContext para que los controladores
 * puedan saber quién está consultando (rol y cliente asociado).
 */
public record UsuarioAutenticado(String username, String rol, Long idCliente) {

    public boolean esAdmin() {
        return "ADMIN".equals(rol);
    }
}
