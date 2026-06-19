package schpapps.recette.domain.ports.repository;

import schpapps.recette.domain.entite.recette.Recette;

import java.util.Optional;

/**
 * Le port des recettes.
 */
public interface RecetteRepository {

    /**
     * Enregistre une recette.
     *
     * @param recette La recette à enregistrer.
     * @return La recette enregistrée.
     */
    Recette save(final Recette recette);

    /**
     * Récupère une recette à partir de son identifiant technique.
     *
     * @param id L'identifiant technique de la recette recherchée.
     * @return La recette, si elle existe.
     */
    Optional<Recette> getById(final String id);

}
