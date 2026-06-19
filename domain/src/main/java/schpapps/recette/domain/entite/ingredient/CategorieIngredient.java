package schpapps.recette.domain.entite.ingredient;

import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * Une catégorie d'ingrédients (hiérarchie).
 */
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString
public class CategorieIngredient {

    @EqualsAndHashCode.Include
    public final String id;

    public final String nom;

    public final CategorieIngredient categorieParent;

    /**
     * Constructeur valué.
     *
     * @param id L'identifiant technique.
     * @param nom Le nom.
     * @param categorieParent La catégorie parente (null si catégorie racine).
     */
    public CategorieIngredient(final String id,
            final String nom,
            final CategorieIngredient categorieParent) {
        this.id = id;
        this.nom = nom;
        this.categorieParent = categorieParent;
    }
}
