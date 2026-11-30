package cl.duoc.elvolcan.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        final String securitySchemeName = "bearerAuth";
        return new OpenAPI()
                .info(new Info()
                        .title("API El Volcán - Full Stack con roles JWT")
                        .version("1.3")
                        .description("API REST de la tienda online El Volcán integrada con el frontend React (Full Stack). "
                                + "Seguridad con JWT y roles: visitante (solo catálogo, login y registro), "
                                + "USER (compras y consulta de sus propios datos) y ADMIN (acceso total). "
                                + "Para probar endpoints protegidos: POST /api/auth/login, copiar el token y pulsar Authorize."))
                .addSecurityItem(new SecurityRequirement().addList(securitySchemeName))
                .components(new Components()
                        .addSecuritySchemes(securitySchemeName,
                                new SecurityScheme()
                                        .name(securitySchemeName)
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")));
    }
}