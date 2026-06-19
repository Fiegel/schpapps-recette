package schpapps.recette.domain.enums;

import lombok.Getter;

import java.util.Arrays;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Les symboles / icônes des étapes d'une recette.
 */
public enum SymboleEtape {

    CHRONO("Attendre", "icon-chrono.svg"),
    COUTEAU("Couper", "icon-couteau.svg"),
    FEU_DOUX("Cuire lentement", "icon-feu-doux.svg"),
    FEU_FORT("Chauffer", "icon-feu-fort.svg"),
    FOUET("Mélanger", "icon-fouet.svg"),
    FOUR("Cuire au four", "icon-four.svg");

    private static final Map<String, SymboleEtape> SYMBOLE_ETAPE_BY_NAME_MAP = Arrays.stream(SymboleEtape.values()).collect(Collectors.toUnmodifiableMap(Enum::name, Function.identity()));

    @Getter
    private final String texteSubstitution;

    @Getter
    private final String cheminIcone;

    /**
     * Constructeur valué.
     *
     * @param texteSubstitution Le texte de substitution en cas de problème d'affichage de l'icône.
     * @param cheminIcone Le chemin de l'icône / symbole à afficher.
     */
    SymboleEtape(final String texteSubstitution, final String cheminIcone) {
        this.texteSubstitution = texteSubstitution;
        this.cheminIcone = cheminIcone;
    }

    /**
     * Retourne le symbole de l'étape d'une recette à partir de sa valeur d'enum.
     *
     * @param name Le nom de l'enum recherchée.
     * @return L'enum recherchée.
     */
    public Optional<SymboleEtape> getByName(final String name) {
        return Optional.ofNullable(SYMBOLE_ETAPE_BY_NAME_MAP.get(name));
    }
}
