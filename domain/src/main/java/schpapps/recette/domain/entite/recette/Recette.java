package schpapps.recette.domain.entite.recette;

import lombok.EqualsAndHashCode;
import lombok.ToString;
import schpapps.recette.domain.entite.ustensile.Ustensile;
import schpapps.recette.domain.valueobject.EtapeRecette;
import schpapps.recette.domain.valueobject.IngredientRecette;
import schpapps.recette.domain.valueobject.PortionRecette;
import schpapps.recette.domain.valueobject.TempsRecette;

import java.util.Set;

/**
 * Une recette de cuisine.
 */
@EqualsAndHashCode(doNotUseGetters = true)
@ToString
public class Recette {

    @EqualsAndHashCode.Include
    public final String id;

    public final String titre;

    public final CategorieRecette categorie;

    public final PortionRecette portion;

    public final Set<IngredientRecette> ingredientSet;

    public final Set<EtapeRecette> etapeSet;

    public final Set<TempsRecette> tempsSet;

    public final Set<Ustensile> ustensileSet;

    /**
     * Constructeur valué.
     *
     * @param id L'identifiant technique.
     * @param titre Le titre.
     * @param categorie La catégorie.
     * @param portion Les portions produites.
     * @param ingredientSet Le set des ingrédients à utiliser avec leur quantité.
     * @param etapeSet Le set des étapes à suivre.
     * @param tempsSet Les différentes durées.
     * @param ustensileSet Le set des ustensiles qu'il faudrait utiliser.
     */
    public Recette(final String id,
            final String titre,
            final CategorieRecette categorie,
            final PortionRecette portion,
            final Set<IngredientRecette> ingredientSet,
            final Set<EtapeRecette> etapeSet,
            final Set<TempsRecette> tempsSet,
            final Set<Ustensile> ustensileSet) {
        this.id = id;
        this.titre = titre;
        this.categorie = categorie;
        this.portion = portion;
        this.ingredientSet = Set.copyOf(ingredientSet);
        this.etapeSet = Set.copyOf(etapeSet);
        this.tempsSet = Set.copyOf(tempsSet);
        this.ustensileSet = Set.copyOf(ustensileSet);
    }
}
