package schpapps.recette.server.rest.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * DTO de la requête de création d'un utiisateur.
 *
 * @param nom Le nom.
 * @param prenom Le prénom.
 */
@Schema(description = "Modèle de données pour créer un utilisateur")
public record CreerUtilisateurRequest(
        @Schema(description = "Le nom de l'utilisateur à créer", example = "Dupont", requiredMode = Schema.RequiredMode.REQUIRED)
        String nom,

        @Schema(description = "Le prénom de l'utilisateur à créer", example = "Jean", requiredMode = Schema.RequiredMode.REQUIRED)
        String prenom) {
}
