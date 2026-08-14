package schpapps.recette.server.integration;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.awaitility.Awaitility;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.client.RestTestClient;
import schpapps.recette.db.ecriture.repository.SpringDataUtilisateurRepository;
import schpapps.recette.server.rest.dto.CreerUtilisateurResponse;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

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
        final String topicName = "utilisateur-events";
        final String jsonPayLoadProvided = """
                {
                    "nom": "Fiegel",
                    "prenom": "Jérémy"
                }
                """;

        final Map<String, Object> consumerConfig = new HashMap<>();
        consumerConfig.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, KAFKA_CONTAINER.getBootstrapServers());
        consumerConfig.put(ConsumerConfig.GROUP_ID_CONFIG, "it-utilisateur-creation-" + UUID.randomUUID());
        consumerConfig.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");
        consumerConfig.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        consumerConfig.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);

        try (KafkaConsumer<String, String> consumer = new KafkaConsumer<>(consumerConfig)) {
            consumer.subscribe(List.of(topicName));
            consumer.poll(Duration.ZERO);

            // When
            final CreerUtilisateurResponse responseActual = restTestClient.post()
                    .uri("/api/utilisateurs")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(jsonPayLoadProvided)
                    .exchange()
                    .expectStatus().isCreated()
                    .expectBody(CreerUtilisateurResponse.class)
                    .returnResult()
                    .getResponseBody();

            // Then
            assertThat(responseActual).isNotNull();
            assertThat(responseActual.id()).isNotBlank();
            assertThat(repository.count()).isEqualTo(1);

            Awaitility.await()
                    .atMost(10, TimeUnit.SECONDS)
                    .pollInterval(Duration.ofMillis(500))
                    .untilAsserted(() -> {
                        final ConsumerRecords<String, String> recordsActual = consumer.poll(Duration.ofMillis(100));
                        assertThat(recordsActual).isNotEmpty();

                        final ConsumerRecord<String, String> recordActual = recordsActual.iterator().next();
                        assertThat(recordActual.topic()).isEqualTo(topicName);
                        assertThat(recordActual.value())
                                .contains("\"nom\":\"Fiegel\"")
                                .contains("\"prenom\":\"Jérémy\"");
                    });
        }
    }
}
