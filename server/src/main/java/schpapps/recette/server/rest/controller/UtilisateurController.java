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
import schpapps.recette.domain.entite.utilisateur.Utilisateur;
import schpapps.recette.domain.scenario.CreerUtilisateurScenario;
import schpapps.recette.server.rest.dto.CreerUtilisateurRequest;
import schpapps.recette.server.rest.dto.CreerUtilisateurResponse;

/**
 * Le controller REST des utilisateurs.
 */
@RequestMapping("/api/utilisateurs")
@RestController
@Tag(name = "Gestion des utilisateurs", description = "API permettant de gérer le cycle de vie des utilisateurs")
public class UtilisateurController {

    private final CreerUtilisateurScenario creerUtilisateurScenario;

    /**
     * Constructeur valué.
     *
     * @param creerUtilisateurScenario Le scénario de création d'un utilisateur.
     */
    public UtilisateurController(final CreerUtilisateurScenario creerUtilisateurScenario) {
        this.creerUtilisateurScenario = creerUtilisateurScenario;
    }

    /**
     * Crée un nouvel utilisateur.
     *
     * @param request La requête de création d'un utilisateur.
     * @return La réponse contenant l'identifiant technique de l'utilisateur créé.
     */
    @PostMapping
    @Operation(summary = "Créer un nouvel utilisateur", description = "Permet d'enregistrer un utilisateur en base de données après validation des données reçues.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201",
                    description = "Utilisateur créé avec succès",
                    content = {@Content(mediaType = "application/json", schema = @Schema(implementation = CreerUtilisateurResponse.class))}),
            @ApiResponse(responseCode = "400",
                    description = "Données d'entrée invalides",
                    content = @Content),
            @ApiResponse(responseCode = "500",
                    description = "Erreur interne du serveur",
                    content = @Content)
    })
    public ResponseEntity<CreerUtilisateurResponse> creerUtilisateur(@Valid @RequestBody CreerUtilisateurRequest request) {
        final CreerUtilisateurScenario.Commande commande = new CreerUtilisateurScenario.Commande(request.nom(), request.prenom());

        final Utilisateur utilisateur = creerUtilisateurScenario.executer(commande);

        final CreerUtilisateurResponse response = CreerUtilisateurResponse.from(utilisateur);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
