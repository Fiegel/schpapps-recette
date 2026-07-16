package schpapps.recette.domain.ports.publisher;

import lombok.Getter;
import schpapps.recette.domain.events.UtilisateurCreeEvent;

import java.util.ArrayList;
import java.util.List;

/**
 * Implémentation factice du publisher des événements liés aux utilisateurs pour les tests du domaine.
 */
public class FakeUtilisateurEventPublisher implements UtilisateurEventPublisher {

    @Getter
    private final List<UtilisateurCreeEvent> utilisateurCreeEventList;

    public FakeUtilisateurEventPublisher() {
        this.utilisateurCreeEventList = new ArrayList<>();
    }

    @Override
    public void publier(final UtilisateurCreeEvent event) {
        utilisateurCreeEventList.add(event);
    }
}
