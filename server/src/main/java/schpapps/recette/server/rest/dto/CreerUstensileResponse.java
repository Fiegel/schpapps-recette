package schpapps.recette.server.rest.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import schpapps.recette.domain.entite.ustensile.Ustensile;

/**
 * DTO de la réponse de création d'un ustensile.
 *
 * @param id L'identifiant technique de l'ustensile créé.
 * @param nom Le nom de l'ustensile créé.
 */
@Schema(description = "Données renvoyées après la création réussie d'un ustensile de cuisine")
public record CreerUstensileResponse(
        @Schema(description = "L'identifiant technique unique généré par le système", example = "uste-four")
        String id,

        @Schema(description = "Le nom de l'ustensile créé", example = "Four")
        String nom) {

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
