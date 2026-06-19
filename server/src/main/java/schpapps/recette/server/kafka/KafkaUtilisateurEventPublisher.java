package schpapps.recette.server.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import schpapps.recette.domain.events.UtilisateurCreeEvent;
import schpapps.recette.domain.ports.publisher.UtilisateurEventPublisher;

/**
 * Le publisher Kafka des événements liés aux utilisateurs.
 */
@Component
public class KafkaUtilisateurEventPublisher implements UtilisateurEventPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    /**
     * Constructeur valué.
     *
     * @param kafkaTemplate Le template Kafka.
     */
    public KafkaUtilisateurEventPublisher(final KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void publier(final UtilisateurCreeEvent utilisateurCreeEvent) {
        kafkaTemplate.send(KafkaTopics.UTILISATEUR_EVENTS, utilisateurCreeEvent.id(), utilisateurCreeEvent);
    }
}
