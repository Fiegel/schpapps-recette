package schpapps.recette.server.rest.dto;

import schpapps.recette.domain.entite.ustensile.Ustensile;

/**
 * DTO de la réponse de création d'un ustensile.
 *
 * @param id L'identifiant technique de l'ustensile créé.
 * @param nom Le nom de l'ustensile créé.
 */
public record CreerUstensileResponse(String id, String nom) {

    /**
     * Convertit un ustensile vers la réponse.
     *
     * @param ustensile L'ustensile à convertir.
     * @return La réponse équivalente.
     */
    public static CreerUstensileResponse from(final Ustensile ustensile) {
        return new CreerUstensileResponse(ustensile.id, ustensile.nom);
    }
}
