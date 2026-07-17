package schpapps.recette.server.rest.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

/**
 * DTO de la requête de création d'un ustensile.
 *
 * @param nom Le nom de l'ustensile à créer.
 */
@Schema(description = "Modèle de données pour créer un ustensile de cuisine")
public record CreerUstensileRequest(
        @NotBlank(message = "Le nom est obligatoire")
        @Schema(description = "Le nom de l'ustensile à créer", example = "Mixeur plongeant", requiredMode = Schema.RequiredMode.REQUIRED)
        String nom) {
}
