package schpapps.recette.domain.valueobject;

import schpapps.recette.domain.entite.ingredient.Ingredient;
import schpapps.recette.domain.enums.SymboleEtape;

import java.util.Set;

/**
 * Une étape d'une recette.
 *
 * @param numero Le numéro.
 * @param symbole Le symbole / l'icône à afficher.
 * @param description La description.
 * @param ingredientSet Les ingrédients mentionnés.
 */
public record EtapeRecette(int numero,
        SymboleEtape symbole,
        String description,
        Set<Ingredient> ingredientSet) {
}
