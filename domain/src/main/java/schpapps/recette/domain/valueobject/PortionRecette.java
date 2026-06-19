package schpapps.recette.domain.valueobject;

import schpapps.recette.domain.enums.UniteMesure;

/**
 * Le produit d'une recette.
 *
 * @param quantite La quantité.
 * @param unite L'unité de mesure (personnes, contenants, masse...).
 */
public record PortionRecette(double quantite, UniteMesure unite) {
}
