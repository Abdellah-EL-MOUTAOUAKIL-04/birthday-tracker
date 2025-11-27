package ma.abdellah_el_moutaouakil.config;

import io.quarkus.arc.profile.UnlessBuildProfile;
import jakarta.ws.rs.core.Application;
import org.eclipse.microprofile.openapi.annotations.Components;
import org.eclipse.microprofile.openapi.annotations.OpenAPIDefinition;
import org.eclipse.microprofile.openapi.annotations.enums.SecuritySchemeIn;
import org.eclipse.microprofile.openapi.annotations.enums.SecuritySchemeType;
import org.eclipse.microprofile.openapi.annotations.info.Contact;
import org.eclipse.microprofile.openapi.annotations.info.Info;
import org.eclipse.microprofile.openapi.annotations.security.SecurityRequirement;
import org.eclipse.microprofile.openapi.annotations.security.SecurityScheme;
import org.eclipse.microprofile.openapi.annotations.servers.Server;

@OpenAPIDefinition(
        info = @Info(
                title = "Birthday Tracker API",
                version = "1.0.0",
                description = "API REST pour gérer les anniversaires de vos amis",
                contact = @Contact(
                        name = "Abdellah EL MOUTAOUAKIL",
                        email = "abdellah@example.com"
                )
        ),
        servers = {
                @Server(url = "http://localhost:8089", description = "Serveur de développement")
        },
        security = @SecurityRequirement(name = "jwt"),
        components = @Components(
                securitySchemes = @SecurityScheme(
                        securitySchemeName = "jwt",
                        type = SecuritySchemeType.HTTP,
                        scheme = "bearer",
                        bearerFormat = "JWT",
                        description = "JWT Authentication"
                )
        )
)
@UnlessBuildProfile("prod")
public class OpenApiConfig extends Application {
}
