package schpapps.recette.server.integration;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.client.RestTestClient;
import schpapps.recette.db.ecriture.repository.SpringDataUstensileRepository;
import schpapps.recette.server.rest.dto.CreerUstensileResponse;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Test d'intégration de la création d'un nouvel ustensile.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
class CreerUstensileIT {

    @Autowired
    private RestTestClient restTestClient;

    @Autowired
    private SpringDataUstensileRepository repository;

    @BeforeEach
    void setUp() {
        repository.deleteAll();
    }

    @Test
    void succes_creer_ustensile() {
        // Given
        final String jsonPayLoadProvided = """
                {
                    "nom": "Four"
                }
                """;

        // When - Then
        restTestClient.post()
                .uri("/api/ustensiles")
                .contentType(MediaType.APPLICATION_JSON)
                .body(jsonPayLoadProvided)
                .exchange()
                .expectStatus().isCreated()
                .expectBody(CreerUstensileResponse.class)
                .value(response -> {
                    assertThat(response).isNotNull();
                    assertThat(response.id()).isNotBlank();
                    assertThat(response.nom()).isEqualTo("Four");
                });
    }
}
