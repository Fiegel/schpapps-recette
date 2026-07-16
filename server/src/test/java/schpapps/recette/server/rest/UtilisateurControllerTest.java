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

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UtilisateurController.class)
@Import(GlobalExceptionHandler.class)
class UtilisateurControllerTest {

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
        mockMvc.perform(post("/api/utilisateurs")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonPayLoadProvided))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(utilisateurProvided.id))
                .andExpect(jsonPath("$.nom").value("Petit"))
                .andExpect(jsonPath("$.prenom").value("Jean"));
    }

    @Test
    void echec_creerUtilisateur_retour_409() throws Exception {
        // Given
        Mockito.when(creerUtilisateurScenario.executer(any(CreerUtilisateurScenario.Commande.class)))
                .thenThrow(new UtilisateurExisteDejaException("L'utilisateur existe déjà"));

        final String jsonPayLoadProvided = """
                {
                    "nom": "Four"
                }
                """;

        // When - Then
        mockMvc.perform(post("/api/utilisateurs")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonPayLoadProvided))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.title").value("Doublon détecté"))
                .andExpect(jsonPath("$.detail").value("L'utilisateur existe déjà"));
    }
}
