package schpapps.recette.server.rest;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import schpapps.recette.domain.entite.ustensile.Ustensile;
import schpapps.recette.domain.exception.UstensileExisteDejaException;
import schpapps.recette.domain.scenario.CreerUstensileScenario;
import schpapps.recette.server.rest.advice.GlobalExceptionHandler;
import schpapps.recette.server.rest.controller.UstensileController;

import static org.hamcrest.Matchers.containsStringIgnoringCase;
import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Test des endpoints des ustensiles.
 */
@WebMvcTest(UstensileController.class)
@Import(GlobalExceptionHandler.class)
class UstensileControllerTest {

    private static final String API_USTENSILES_URI = "/api/ustensiles";

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CreerUstensileScenario creerUstensileScenario;

    @Test
    void succes_creerUstensile_retour_201() throws Exception {
        // Given
        final Ustensile ustensileProvided = Ustensile.generer("Four");
        Mockito.when(creerUstensileScenario.executer(any(CreerUstensileScenario.Commande.class)))
                .thenReturn(ustensileProvided);

        final String jsonPayLoadProvided = """
                {
                    "nom": "Four"
                }
                """;

        // When - Then
        mockMvc.perform(post(API_USTENSILES_URI)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonPayLoadProvided))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(ustensileProvided.id))
                .andExpect(jsonPath("$.nom").value("Four"));
    }

    @Test
    void echec_creerUstensile_retour_400() throws Exception {
        // Given
        final String jsonPayLoadProvided = """
                {
                    "nom": "  "
                }
                """;

        // When - Then
        mockMvc.perform(post(API_USTENSILES_URI)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonPayLoadProvided))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.detail").value(containsStringIgnoringCase("invalide")))
                .andExpect(jsonPath("$.errors.nom").exists());
    }

    @Test
    void echec_creerUstensile_retour_409() throws Exception {
        // Given
        Mockito.when(creerUstensileScenario.executer(any(CreerUstensileScenario.Commande.class)))
                .thenThrow(new UstensileExisteDejaException("L'ustensile existe déjà"));

        final String jsonPayLoadProvided = """
                {
                    "nom": "Four"
                }
                """;

        // When - Then
        mockMvc.perform(post(API_USTENSILES_URI)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonPayLoadProvided))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.title").value(containsStringIgnoringCase("doublon")))
                .andExpect(jsonPath("$.detail").value(containsStringIgnoringCase("existe déjà")));
    }
}
