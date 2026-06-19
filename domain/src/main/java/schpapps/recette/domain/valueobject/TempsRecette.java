package schpapps.recette.domain.valueobject;

import java.time.Duration;

/**
 * Une durée à ajouter à une recette.
 *
 * @param type Le type de la durée.
 * @param duree La valeur de la durée.
 */
public record TempsRecette(TypeDuree type, Duration duree) {

    public enum TypeDuree {

        CUISSON,
        MARINADE,
        PREPARATION,
        REPOS

    }
}
