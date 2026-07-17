package schpapps.recette.server.integration;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.client.RestTestClient;
import schpapps.recette.db.ecriture.repository.SpringDataUtilisateurRepository;
import schpapps.recette.server.rest.dto.CreerUtilisateurResponse;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Test d'intégration de la création d'un nouvel utilisateur.
 */
public class CreerUtilisateurIT extends AbstractIntegrationTest {

    @Autowired
    private RestTestClient restTestClient;

    @Autowired
    private SpringDataUtilisateurRepository repository;

    @BeforeEach
    void setUp() {
        repository.deleteAll();
    }

    @Test
    void succes_creer_utilisateur() throws InterruptedException {
        // Given
        final String jsonPayLoadProvided = """
                {
                    "nom": "Fiegel",
                    "prenom": "Jérémy"
                }
                """;

        // When - Then
        restTestClient.post()
                .uri("/api/utilisateurs")
                .contentType(MediaType.APPLICATION_JSON)
                .body(jsonPayLoadProvided)
                .exchange()
                .expectStatus().isCreated()
                .expectBody(CreerUtilisateurResponse.class)
                .value(response -> {
                    assertThat(response).isNotNull();
                    assertThat(response.id()).isNotBlank();
                });
    }
}
