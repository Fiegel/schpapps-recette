package schpapps.recette.server.rest.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import schpapps.recette.domain.entite.ustensile.Ustensile;
import schpapps.recette.domain.scenario.CreerUstensileScenario;
import schpapps.recette.server.rest.dto.CreerUstensileRequest;
import schpapps.recette.server.rest.dto.CreerUstensileResponse;

/**
 * Le controller REST des ustensiles.
 */
@RequestMapping("/api/ustensiles")
@RestController
@Tag(name = "Gestion des ustensiles", description = "API permettant de gérer le cycle de vie des ustensiles de cuisine")
public class UstensileController {

    private final CreerUstensileScenario creerUstensileScenario;

    /**
     * Constructeur valué.
     *
     * @param creerUstensileScenario Le scénario de création d'un ustensile.
     */
    public UstensileController(final CreerUstensileScenario creerUstensileScenario) {
        this.creerUstensileScenario = creerUstensileScenario;
    }

    /**
     * Crée un nouvel ustensile.
     *
     * @param request La requête de création d'un ustensile.
     * @return La réponse contenant l'ustensile créé.
     */
    @PostMapping
    @Operation(summary = "Créer un nouvel ustensile", description = "Permet d'enregistrer un ustensile de cuisine en base de données après validation des données reçues.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201",
                    description = "Ustensile créé avec succès",
                    content = {@Content(mediaType = "application/json", schema = @Schema(implementation = CreerUstensileResponse.class))}),
            @ApiResponse(responseCode = "400",
                    description = "Données d'entrée invalides",
                    content = @Content),
            @ApiResponse(responseCode = "500",
                    description = "Erreur interne du serveur",
                    content = @Content)
    })
    public ResponseEntity<CreerUstensileResponse> creerUstensile(@Valid @RequestBody CreerUstensileRequest request) {
        final CreerUstensileScenario.Commande commande = new CreerUstensileScenario.Commande(request.nom());

        final Ustensile ustensile = creerUstensileScenario.executer(commande);

        final CreerUstensileResponse response = CreerUstensileResponse.from(ustensile);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
