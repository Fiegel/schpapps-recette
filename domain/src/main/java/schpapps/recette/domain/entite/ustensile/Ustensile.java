package schpapps.recette.domain.entite.ustensile;

import lombok.EqualsAndHashCode;
import lombok.ToString;
import schpapps.recette.domain.util.TextUtils;

/**
 * Un ustensile de cuisine.
 */
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString
public class Ustensile {

    private static final String PREFIXE_ID = "uste-";

    @EqualsAndHashCode.Include
    public final String id;

    public final String nom;

    /**
     * Constructeur valué.
     *
     * @param id L'identifiant technique.
     * @param nom Le nom de l'ustensile.
     */
    private Ustensile(final String id, final String nom) {
        this.id = id;
        this.nom = nom;
    }

    /**
     * Crée un ustensile avec un identifiant technique lisible basé sur son nom.
     * "Plaque de cuisson" -> ID: "uste-plaque-de-cuisson"
     *
     * @param nom Le nom de l'ustensile.
     * @return Le nouvel ustensile.
     */
    public static Ustensile generer(final String nom) {
        final String idGenere = PREFIXE_ID + TextUtils.slugifier(nom);

        return new Ustensile(idGenere, nom);
    }

    /**
     * Recrée un Ustensile à partir de l'ensemble de ses données.
     *
     * @param id L'identifiant technique.
     * @param nom Le nom de l'ustensile.
     * @return L'Ustensile correspondant.
     */
    public static Ustensile restaurer(final String id, final String nom) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Un Ustensile restauré doit avoir un id");
        }

        return new Ustensile(id, nom);
    }
}
