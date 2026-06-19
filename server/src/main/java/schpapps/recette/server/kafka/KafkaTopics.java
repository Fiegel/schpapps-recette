package schpapps.recette.server.kafka;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class KafkaTopics {

    public static String UTILISATEUR_EVENTS;

    // Spring va injecter la valeur du fichier properties au démarrage
    @Value("${app.kafka.topics.utilisateurs-events}")
    public void setUtilisateurEventsTopic(final String topic) {
        KafkaTopics.UTILISATEUR_EVENTS = topic;
    }
}
