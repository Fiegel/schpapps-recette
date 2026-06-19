package schpapps.recette.domain.ports.repository;

import schpapps.recette.domain.entite.ingredient.Ingredient;

import java.util.Optional;

/**
 * Le port des ingrédients.
 */
public interface IngredientRepository {

    /**
     * Enregistre un ingrédient.
     *
     * @param ingredient L'ingrédient à enregistrer.
     * @return L'ingrédient enregistré.
     */
    Ingredient save(final Ingredient ingredient);

    /**
     * Récupère un ingrédient à partir de son identifiant technique.
     *
     * @param id L'identifiant technique de l'ingrédient recherché.
     * @return L'ingrédient, s'il existe.
     */
    Optional<Ingredient> getById(final String id);

}
