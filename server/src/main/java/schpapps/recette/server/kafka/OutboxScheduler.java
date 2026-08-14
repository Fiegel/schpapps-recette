package schpapps.recette.server.kafka;

import jakarta.transaction.Transactional;
import org.springframework.data.domain.Limit;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import schpapps.recette.db.ecriture.model.OutboxEventModel;
import schpapps.recette.db.ecriture.repository.SpringDataOutboxEventRepository;

import java.util.List;

@Component
public class OutboxScheduler {

    private static final String TOPIC_SUFFIX = "-events";
    private static final int BATCH_SIZE = 50;

    private final SpringDataOutboxEventRepository repository;
    private final KafkaTemplate<String, String> kafkaTemplate;

    public OutboxScheduler(final SpringDataOutboxEventRepository repository, final KafkaTemplate<String, String> kafkaTemplate) {
        this.repository = repository;
        this.kafkaTemplate = kafkaTemplate;
    }

    @Scheduled(fixedDelay = 500)
    @Transactional
    public void processOutbox() {
        final List<OutboxEventModel> pendingEventModelList = repository.findByStatusOrderByOccurredOnAsc(OutboxEventModel.OutboxStatus.PENDING, Limit.of(BATCH_SIZE));

        for (final OutboxEventModel eventModel : pendingEventModelList) {
            final String topicName = eventModel.getAggregateType().toLowerCase() + TOPIC_SUFFIX;

            // On envoie le JSON brut sur Kafka.
            // Clé = aggregateId (pour garantir l'ordre par agrégat dans les partitions Kafka)
            kafkaTemplate.send(topicName, eventModel.getAggregateId(), eventModel.getPayload())
                    .whenComplete((result, ex) -> {
                        if (ex == null) {
                            eventModel.setStatus(OutboxEventModel.OutboxStatus.PROCESSED);
                            repository.save(eventModel);
                        } else {
                            eventModel.setStatus(OutboxEventModel.OutboxStatus.FAILED);
                            repository.save(eventModel);
                        }
                    });
        }
    }
}