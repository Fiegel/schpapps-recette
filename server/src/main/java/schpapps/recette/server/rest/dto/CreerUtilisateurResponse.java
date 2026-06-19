package schpapps.recette.server.rest.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import schpapps.recette.domain.entite.utilisateur.Utilisateur;

/**
 * DTO de la réponse de création d'un utilisateur.
 *
 * @param id L'identifiant technique de l'utilisateur créé.
 */
@Schema(description = "Données renvoyées après la création réussie d'un utilisateur")
public record CreerUtilisateurResponse(
        @Schema(description = "L'identifiant technique unique généré par le système", example = "util-1234")
        String id) {

    /**
     * Convertit un utilisateur vers la réponse.
     *
     * @param utilisateur L'utilisateur à convertir.
     * @return La réponse équivalente.
     */
    public static CreerUtilisateurResponse from(final Utilisateur utilisateur) {
        return new CreerUtilisateurResponse(utilisateur.id);
    }
}
