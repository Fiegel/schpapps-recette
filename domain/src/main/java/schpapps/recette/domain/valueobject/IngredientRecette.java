package schpapps.recette.domain.valueobject;

import schpapps.recette.domain.entite.ingredient.Ingredient;
import schpapps.recette.domain.enums.PrecisionIngredient;
import schpapps.recette.domain.enums.UniteMesure;

/**
 * Un ingrédient ajouté dans une recette.
 *
 * @param ingredient L'ingrédient.
 * @param quantite La quantité à utiliser.
 * @param unite L'unité.
 * @param precision La précision (si préparation spéciale de l'ingrédient).
 * @param isObligatoire False si cet ingrédient n'est qu'un "twist".
 */
public record IngredientRecette(Ingredient ingredient,
        double quantite,
        UniteMesure unite,
        PrecisionIngredient precision,
        boolean isObligatoire) {
}
