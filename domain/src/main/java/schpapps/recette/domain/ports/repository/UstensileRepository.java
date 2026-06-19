package schpapps.recette.domain.ports.repository;

import schpapps.recette.domain.entite.ustensile.Ustensile;

import java.util.Optional;

/**
 * Le port des ustensiles.
 */
public interface UstensileRepository {

    /**
     * Enregistre un ustensile.
     *
     * @param ustensile L'ustensile à enregistrer.
     * @return L'ustensile enregistré.
     */
    Ustensile save(final Ustensile ustensile);

    /**
     * Récupère un ustensile à partir de son identifiant technique.
     *
     * @param id L'identifiant technique de l'ustensile recherché.
     * @return L'ustensile, si trouvé.
     */
    Optional<Ustensile> getById(final String id);

    /**
     * Détermine si un ustensile avec l'identifiant technique donné existe déjà.
     *
     * @param id L'identifiant technique de l'ustensile recherché.
     * @return True si l'ustensile existe.
     */
    boolean existsById(final String id);

}
