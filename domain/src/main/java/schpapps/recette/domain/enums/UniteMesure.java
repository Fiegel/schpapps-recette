package schpapps.recette.domain.enums;

import lombok.Getter;

import java.util.Arrays;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Les différentes unités de mesure à utiliser pour les résultats et les ingrédients des recettes.
 */
public enum UniteMesure {

    // Masses
    GRAMME("gramme", "g"),
    KILOGRAMME("kilogramme", "kg"),

    // Liquides
    MILLILITRE("millilitre", "ml"),
    CENTILITRE("centilitre", "cl"),
    LITRE("litre", "l"),

    // Cuillère
    CUILLERE_A_CAFE("cuillère à café", "c.à.c", "cuillères à café"),
    CUILLERE_A_SOUPE("cuillère à soupe", "c.à.s", "cuillères à soupes"),

    // Autres contenants
    POT_YAOURT("pot de yaourt", "pot", "pots de yaourt"),

    // Autre
    PERSONNE("personne", "pers"),
    PIECE("pièce", "pcs");

    public static final String DEFAULT_SUFFIXE_PLURIEL = "s";
    public static final double DEFAULT_QUANTITE = 0;

    private static final Map<String, UniteMesure> UNITE_MESURE_BY_NAME_MAP = Arrays.stream(UniteMesure.values()).collect(Collectors.toUnmodifiableMap(Enum::name, Function.identity()));

    private final String nomSingulier;

    @Getter
    private final String abreviation;

    private final String nomPluriel;

    /**
     * Constructeur avec un pluriel par défaut (suffixé "s").
     *
     * @param nomSingulier Le nom de l'unité de mesure au singulier.
     * @param abreviation L'abréviation à utiliser.
     */
    UniteMesure(final String nomSingulier, final String abreviation) {
        this.nomSingulier = nomSingulier;
        this.abreviation = abreviation;
        this.nomPluriel = nomSingulier + DEFAULT_SUFFIXE_PLURIEL;
    }

    /**
     * Constructeur valué.
     *
     * @param nomSingulier Le nom de l'unité de mesure au singulier.
     * @param abreviation L'abréviation à utiliser.
     * @param nomPluriel Le nom de l'unité de mesure au pluriel.
     */
    UniteMesure(final String nomSingulier, final String abreviation, final String nomPluriel) {
        this.nomSingulier = nomSingulier;
        this.abreviation = abreviation;
        this.nomPluriel = nomPluriel;
    }

    /**
     * Donne le nom complet de l'unité de mesure en fonction d'une quantité (plusieurs si >= 2).
     *
     * @param quantite La quantité, pour décider de la forme singulier ou pluriel à employer.
     * @return Le nom au singulier ou au pluriel.
     */
    public String getNomComplet(final double quantite) {
        return Math.abs(quantite) < 2.0 ? nomSingulier : nomPluriel;
    }

    /**
     * Donne le nom complet sous forme singulier.
     *
     * @return Le nom au singulier.
     */
    public String getNomComplet() {
        return this.getNomComplet(DEFAULT_QUANTITE);
    }

    /**
     * Retourne l'unité de mesure à partir de sa valeur d'enum.
     *
     * @param name Le nom de l'enum recherchée.
     * @return L'enum recherchée.
     */
    public Optional<UniteMesure> getByName(final String name) {
        return Optional.ofNullable(UNITE_MESURE_BY_NAME_MAP.get(name));
    }
}
