package schpapps.recette.domain.ports.repository;

import schpapps.recette.domain.entite.utilisateur.Utilisateur;

import java.util.Optional;

/**
 * Le port des utilisateurs.
 */
public interface UtilisateurRepository {

    /**
     * Enregistre un utilisateur.
     *
     * @param utilisateur L'utilisateur à enregistrer.
     * @return L'utilisateur enregistré.
     */
    Utilisateur save(final Utilisateur utilisateur);

    /**
     * Récupère un utilisateur à partir de son identifiant technique.
     *
     * @param id L'identifiant technique de l'utilisateur recherché.
     * @return L'utilisateur, si trouvé.
     */
    Optional<Utilisateur> getById(final String id);

    /**
     * Détermine si un utilisateur avec l'identifiant technique donné existe déjà.
     *
     * @param id L'identifiant technique de l'utilisateur recherché.
     * @return True si l'utilisateur existe.
     */
    boolean existsById(final String id);

}
