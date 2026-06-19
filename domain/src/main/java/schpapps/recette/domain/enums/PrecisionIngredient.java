package schpapps.recette.domain.enums;

import java.util.Arrays;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Les différentes précisions que l'on peut apporter à un ingrédient de recette.
 */
public enum PrecisionIngredient {

    COUPE_EN_DES("coupé en dés", "coupés en dés", "coupée en dés", "coupées en dés"),
    EMINCE("émincé"),
    FONDU("fondu"),
    RAPE("râpé");

    private static final String DEFAULT_SUFFIXE_FEMININ = "e";

    private static final String DEFAULT_SUFFIXE_PLURIEL = "s";

    private static final double DEFAULT_QUANTITE = 0;

    private static final boolean DEFAULT_GENRE = false;

    private static final Map<String, PrecisionIngredient> PRECISION_INGREDIENT_BY_NAME_MAP = Arrays.stream(PrecisionIngredient.values())
            .collect(Collectors.toUnmodifiableMap(Enum::name, Function.identity()));

    private final String nomMasculinSingulier;

    private final String nomMasculinPluriel;

    private final String nomFemininSingulier;

    private final String nomFemininPluriel;

    /**
     * Constructeur pour les précisions sans règle féminin/pluriel spéciale (+e +s).
     *
     * @param nomMasculinSingulier La précision sous sa forme masculin singulier.
     */
    PrecisionIngredient(final String nomMasculinSingulier) {
        this.nomMasculinSingulier = nomMasculinSingulier;
        this.nomMasculinPluriel = nomMasculinSingulier + DEFAULT_SUFFIXE_PLURIEL;
        this.nomFemininSingulier = nomMasculinSingulier + DEFAULT_SUFFIXE_FEMININ;
        this.nomFemininPluriel = nomMasculinSingulier + DEFAULT_SUFFIXE_FEMININ + DEFAULT_SUFFIXE_PLURIEL;
    }

    /**
     * Constructeur valué.
     *
     * @param nomMasculinSingulier La précision sous sa forme masculin singulier.
     * @param nomMasculinPluriel La précision sous sa forme masculin pluriel.
     * @param nomFemininSingulier La précision sous sa forme féminin singulier.
     * @param nomFemininPluriel La précision sous sa forme féminin pluriel.
     */
    PrecisionIngredient(final String nomMasculinSingulier, final String nomMasculinPluriel, final String nomFemininSingulier, final String nomFemininPluriel) {
        this.nomMasculinSingulier = nomMasculinSingulier;
        this.nomMasculinPluriel = nomMasculinPluriel;
        this.nomFemininSingulier = nomFemininSingulier;
        this.nomFemininPluriel = nomFemininPluriel;
    }

    /**
     * Donne le nom complet de la précision en fonction d'une quantité (plusieurs si >= 2) et du genre.
     *
     * @param quantite La quantité de l'ingrédient concerné par la précision.
     * @param isFeminin True si l'ingrédient est au féminin.
     * @return La forme du nom de la précision correspondante aux conditions.
     */
    public String getNomComplet(final double quantite, final boolean isFeminin) {
        final boolean isPluriel = Math.abs(quantite) >= 2.0;

        if (isPluriel && isFeminin) {
            return nomFemininPluriel;
        } else if (isPluriel) {
            return nomMasculinPluriel;
        } else if (isFeminin) {
            return nomFemininSingulier;
        } else {
            return nomMasculinSingulier;
        }
    }

    /**
     * Donne le nom complet de la précision au masculin, mais au pluriel si la quantité est sup. à 2.
     *
     * @param quantite La quantité de l'ingrédient concerné par la précision.
     * @return La forme du nom de la précision correspondante aux conditions.
     */
    public String getNomComplet(final double quantite) {
        return getNomComplet(quantite, DEFAULT_GENRE);
    }

    /**
     * Donne le nom complet de la précision au singulier, mais en fonction du genre de l'ingrédient lié.
     *
     * @param isFeminin True si la précision doit être retournée sous sa forme féminin.
     * @return La forme du nom de la précision correspondante aux conditions.
     */
    public String getNomComplet(final boolean isFeminin) {
        return getNomComplet(DEFAULT_QUANTITE, isFeminin);
    }

    /**
     * Donne le nom complet de la précision au masculin singulier.
     *
     * @return La forme du nom de la précision correspondante aux conditions.
     */
    public String getNomComplet() {
        return getNomComplet(DEFAULT_QUANTITE, DEFAULT_GENRE);
    }

    /**
     * Retourne la précision à partir de sa valeur d'enum.
     *
     * @param name Le nom de l'enum recherchée.
     * @return L'enum recherchée.
     */
    public Optional<PrecisionIngredient> getByName(final String name) {
        return Optional.ofNullable(PRECISION_INGREDIENT_BY_NAME_MAP.get(name));
    }
}
