package schpapps.recette.domain.entite.ingredient;

import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.UUID;

/**
 * Un ingrédient de cuisine.
 */
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString
public class Ingredient {

    private static final String PREFIXE_ID = "ingr-";

    @EqualsAndHashCode.Include
    public final String id;

    public final String nom;

    public final CategorieIngredient categorie;

    /**
     * Constructeur valué.
     *
     * @param id L'identifiant technique.
     * @param nom Le nom de l'ingrédient.
     * @param categorie La catégorie de l'ingrédient.
     */
    public Ingredient(final String id,
            final String nom,
            final CategorieIngredient categorie) {
        this.id = id;
        this.nom = nom;
        this.categorie = categorie;
    }

    /**
     * Crée un nouvel ingrédient.
     *
     * @param nom Le nom.
     * @param categorie La catégorie.
     * @return Le nouvel ingrédient.
     */
    public static Ingredient generer(final String nom, final CategorieIngredient categorie) {
        final String idGenere = PREFIXE_ID + UUID.randomUUID();

        return new Ingredient(idGenere, nom, categorie);
    }
}
