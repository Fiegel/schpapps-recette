package schpapps.recette.domain.ports.publisher;

import schpapps.recette.domain.events.UtilisateurCreeEvent;

/**
 * Le port des publications d'événements liés aux utilisateurs.
 */
public interface UtilisateurEventPublisher {

    /**
     * Publie l'événement de la création d'un utilisateur.
     *
     * @param utilisateurCreeEvent L'événement à publier.
     */
    void publier(final UtilisateurCreeEvent utilisateurCreeEvent);

}
