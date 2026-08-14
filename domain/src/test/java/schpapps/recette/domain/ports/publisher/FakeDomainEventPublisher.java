package schpapps.recette.domain.ports.publisher;

import lombok.Getter;
import schpapps.recette.domain.events.DomainEvent;

import java.util.ArrayList;
import java.util.List;

/**
 * Implémentation factice du publisher des événements pour les tests du domaine.
 */
public class FakeDomainEventPublisher implements DomainEventPublisher {

    @Getter
    private final List<DomainEvent> domainEventList;

    public FakeDomainEventPublisher() {
        this.domainEventList = new ArrayList<>();
    }

    @Override
    public void publier(final DomainEvent event) {
        domainEventList.add(event);
    }
}
