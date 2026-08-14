package schpapps.recette.db.adapter.ecriture;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import schpapps.recette.db.ecriture.adapter.OutboxDomainEventPublisherAdapter;
import schpapps.recette.db.ecriture.model.OutboxEventModel;
import schpapps.recette.db.ecriture.repository.SpringDataOutboxEventRepository;
import schpapps.recette.domain.enums.AggregateType;
import schpapps.recette.domain.enums.EventType;
import schpapps.recette.domain.events.DomainEvent;
import schpapps.recette.domain.events.UtilisateurCreeEvent;
import tools.jackson.databind.json.JsonMapper;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Tests du repository des événements (outbox) du domaine.
 */
@DataJpaTest
public class OutboxDomainEventPublisherAdapterTest {

    @Autowired
    private SpringDataOutboxEventRepository springDataRepository;

    private OutboxDomainEventPublisherAdapter publisherAdapter;

    @BeforeEach
    void setUp() {
        final JsonMapper jsonMapper = new JsonMapper();
        this.publisherAdapter = new OutboxDomainEventPublisherAdapter(springDataRepository, jsonMapper);
    }

    @Test
    void succes_save_and_retrieve() {
        // Given
        final DomainEvent domainEventProvided = new UtilisateurCreeEvent(UUID.randomUUID().toString(),
                "util-123",
                "John",
                "Doe",
                Instant.now());

        // When
        publisherAdapter.publier(domainEventProvided);
        final Optional<OutboxEventModel> modelOptionalActual = springDataRepository.findById(domainEventProvided.eventId());

        // Then
        assertThat(modelOptionalActual).isPresent();
        final OutboxEventModel modelActual = modelOptionalActual.get();

        assertThat(modelActual.getId()).isEqualTo(domainEventProvided.eventId());
        assertThat(modelActual.getAggregateType()).isEqualTo(AggregateType.UTILISATEUR.name());
        assertThat(modelActual.getAggregateId()).isEqualTo(domainEventProvided.aggregateId());
        assertThat(modelActual.getEventType()).isEqualTo(EventType.UTILISATEUR_CREE.name());
        assertThat(modelActual.getOccurredOn()).isEqualTo(domainEventProvided.occurredOn());
        assertThat(modelActual.getStatus()).isEqualTo(OutboxEventModel.OutboxStatus.PENDING);

        assertThat(modelActual.getPayload()).isNotBlank()
                .contains("nom", "prenom", "John", "Doe");
    }
}
