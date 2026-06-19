package schpapps.recette.domain.entite.recette;

import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * Une catégorie de recettes (hiérarchie).
 */
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString
public class CategorieRecette {

    @EqualsAndHashCode.Include
    public final String id;

    public final String nom;

    public final CategorieRecette categorieParent;

    /**
     * Constructeur valué.
     *
     * @param id L'identifiant technique.
     * @param nom Le nom.
     * @param categorieParent La catégorie parente (null si catégorie racine).
     */
    public CategorieRecette(final String id,
            final String nom,
            final CategorieRecette categorieParent) {
        this.id = id;
        this.nom = nom;
        this.categorieParent = categorieParent;
    }
}
