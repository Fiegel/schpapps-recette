package schpapps.recette.server.rest.controller;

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
    public ResponseEntity<CreerUstensileResponse> creerUstensile(@RequestBody CreerUstensileRequest request) {
        final CreerUstensileScenario.Commande commande = new CreerUstensileScenario.Commande(request.nom());

        final Ustensile ustensile = creerUstensileScenario.executer(commande);

        final CreerUstensileResponse response = CreerUstensileResponse.from(ustensile);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
