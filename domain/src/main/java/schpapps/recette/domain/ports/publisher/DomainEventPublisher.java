package schpapps.recette.domain.ports.publisher;

import schpapps.recette.domain.events.DomainEvent;

/**
 * Le port générique des publications d'événements du domain.
 */
public interface DomainEventPublisher {

    /**
     * Publie l'événement du domain.
     *
     * @param domainEvent L'événement à publier.
     */
    void publier(final DomainEvent domainEvent);

}
