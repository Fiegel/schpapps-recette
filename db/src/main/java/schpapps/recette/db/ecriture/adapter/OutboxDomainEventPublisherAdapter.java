package schpapps.recette.db.ecriture.adapter;

import org.springframework.stereotype.Component;
import schpapps.recette.db.ecriture.model.OutboxEventModel;
import schpapps.recette.db.ecriture.repository.SpringDataOutboxEventRepository;
import schpapps.recette.domain.events.DomainEvent;
import schpapps.recette.domain.ports.publisher.DomainEventPublisher;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.json.JsonMapper;

/**
 * L'adaptateur du publisher d'événements du domain.
 */
@Component
public class OutboxDomainEventPublisherAdapter implements DomainEventPublisher {

    private final SpringDataOutboxEventRepository springDataOutboxEventRepository;
    private final JsonMapper jsonMapper;

    /**
     * Constructeur valué.
     *
     * @param springDataOutboxEventRepository Le repository JPA des événements.
     * @param jsonMapper L'object mapper pour la sérialisation des données.
     */
    public OutboxDomainEventPublisherAdapter(final SpringDataOutboxEventRepository springDataOutboxEventRepository, final JsonMapper jsonMapper) {
        this.springDataOutboxEventRepository = springDataOutboxEventRepository;
        this.jsonMapper = jsonMapper;
    }

    @Override
    public void publier(final DomainEvent domainEvent) {
        try {
            // Sérialisation du record/objet en JSON brut
            final String payloadJson = jsonMapper.writeValueAsString(domainEvent);

            final OutboxEventModel outboxEventModel = new OutboxEventModel();
            outboxEventModel.setId(domainEvent.eventId());
            outboxEventModel.setAggregateType(domainEvent.aggregateType().name());
            outboxEventModel.setAggregateId(domainEvent.aggregateId());
            outboxEventModel.setEventType(domainEvent.eventType().name());
            outboxEventModel.setPayload(payloadJson);
            outboxEventModel.setOccurredOn(domainEvent.occurredOn());
            outboxEventModel.setStatus(OutboxEventModel.OutboxStatus.PENDING);

            // Sauvegarde dans la même transaction BDD que l'entité métier !
            springDataOutboxEventRepository.save(outboxEventModel);

        } catch (final JacksonException e) {
            throw new RuntimeException("Erreur de sérialisation de l'événement Outbox", e);
        }
    }
}
