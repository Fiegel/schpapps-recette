package schpapps.recette.server.rest;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import schpapps.recette.domain.entite.utilisateur.Utilisateur;
import schpapps.recette.domain.scenario.CreerUtilisateurScenario;
import schpapps.recette.server.rest.advice.GlobalExceptionHandler;
import schpapps.recette.server.rest.controller.UtilisateurController;

import static org.hamcrest.Matchers.containsStringIgnoringCase;
import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Tests des endpoints des utilisateurs.
 */
@WebMvcTest(UtilisateurController.class)
@Import(GlobalExceptionHandler.class)
class UtilisateurControllerTest {

    private static final String API_UTILISATEURS_URI = "/api/utilisateurs";

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CreerUtilisateurScenario creerUtilisateurScenario;

    @Test
    void succes_creerUtilisateur_retour_201() throws Exception {
        // Given
        final Utilisateur utilisateurProvided = Utilisateur.generer("Petit", "Jean");
        Mockito.when(creerUtilisateurScenario.executer(any(CreerUtilisateurScenario.Commande.class)))
                .thenReturn(utilisateurProvided);

        final String jsonPayLoadProvided = """
                {
                    "nom": "Petit",
                    "prenom": "Jean"
                }
                """;

        // When - Then
        mockMvc.perform(post(API_UTILISATEURS_URI)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonPayLoadProvided))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(utilisateurProvided.id));
    }

    @Test
    void echec_creerUtilisateur_retour_400() throws Exception {
        // Given
        final String jsonPayLoadProvided = """
                {
                    "nom": "  ",
                    "prenom": "Jean"
                }
                """;

        // When - Then
        mockMvc.perform(post(API_UTILISATEURS_URI)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonPayLoadProvided))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.detail").value(containsStringIgnoringCase("invalide")))
                .andExpect(jsonPath("$.errors.nom").exists());
    }
}
