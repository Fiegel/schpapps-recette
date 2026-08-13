package schpapps.recette.server.rest.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

/**
 * DTO de la requête de création d'un utilisateur.
 *
 * @param nom Le nom.
 * @param prenom Le prénom.
 */
@Schema(description = "Modèle de données pour créer un utilisateur")
public record CreerUtilisateurRequest(
        @NotBlank(message = "Le nom est obligatoire")
        @Schema(description = "Le nom de l'utilisateur à créer", example = "Dupont", requiredMode = Schema.RequiredMode.REQUIRED)
        String nom,

        @NotBlank(message = "Le prénom est obligatoire")
        @Schema(description = "Le prénom de l'utilisateur à créer", example = "Jean", requiredMode = Schema.RequiredMode.REQUIRED)
        String prenom) {
}
