package schpapps.recette.domain.events;

import schpapps.recette.domain.entite.utilisateur.Utilisateur;

/**
 * Event représentant la création d'un utilisateur.
 *
 * @param id L'identifiant technique de l'utilisateur.
 * @param nom Le nom.
 * @param prenom Le prénom.
 */
public record UtilisateurCreeEvent(String id, String nom, String prenom) {

    /**
     * Génère l'event à partir d'un utilisateur.
     *
     * @param utilisateur L'utilisateur source.
     * @return L'event généré.
     */
    public static UtilisateurCreeEvent from(final Utilisateur utilisateur) {
        return new UtilisateurCreeEvent(utilisateur.id, utilisateur.nom, utilisateur.prenom);
    }
}
