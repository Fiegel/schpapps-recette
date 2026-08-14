package schpapps.recette.domain.events;

import schpapps.recette.domain.enums.AggregateType;
import schpapps.recette.domain.enums.EventType;

import java.time.Instant;

public interface DomainEvent {

    /**
     * L'UUID de l'événement.
     *
     * @return L'UUID de l'événement.
     */
    String eventId();

    /**
     * L'ID de l'agrégat associé à l'événement -> Clé de partition Kafka.
     *
     * @return L'ID de l'agrégat.
     */
    String aggregateId();

    /**
     * Le type de l'agrégat associé à l'événement.
     *
     * @return Le type de l'agrégat (USTENSILE, UTILISATEUR...).
     */
    AggregateType aggregateType();

    /**
     * Le type de l'événement.
     *
     * @return Le type de l'événement (USTENSILE_CREE, UTILISATEUR_MODIFIE...).
     */
    EventType eventType();

    /**
     * La date/heure de création de l'événement.
     *
     * @return La date/heure de création.
     */
    Instant occurredOn();

}
