package schpapps.recette.server.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Collections;

/**
 * La configuration d'OpenAPI.
 */
@Configuration
public class OpenApiConfiguration {

    @Value("${info.app.version:unknown}")
    private String appVersion;

    @Bean
    public OpenAPI customOpenAPI() {
        final Contact contact = new Contact().name("Jeremy FIEGEL").email("jeremy.fiegel@hotmail.fr");

        final Server localServer = new Server().url("http://localhost:8080").description("Serveur local");

        return new OpenAPI().info(new Info()
                        .title("Schpapps / Recette")
                        .description("Documentation complète des endpoints de l'application.")
                        .version(appVersion)
                        .contact(contact))
                .servers(Collections.singletonList(localServer));
    }
}
