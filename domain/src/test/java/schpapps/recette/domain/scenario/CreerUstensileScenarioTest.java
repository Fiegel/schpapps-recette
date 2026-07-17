package schpapps.recette.domain.scenario;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import schpapps.recette.domain.entite.ustensile.Ustensile;
import schpapps.recette.domain.exception.UstensileExisteDejaException;
import schpapps.recette.domain.ports.repository.FakeUstensileRepository;
import schpapps.recette.domain.provider.BlankStringsProvider;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Test du scénario de création d'un ustensile.
 */
class CreerUstensileScenarioTest {

    private FakeUstensileRepository ustensileRepository;

    private CreerUstensileScenario creerUstensileScenario;

    @BeforeEach
    void setUp() {
        this.ustensileRepository = new FakeUstensileRepository();
        this.creerUstensileScenario = new CreerUstensileScenario(ustensileRepository);
    }

    @Test
    void succes_quand_tout_est_valide() {
        // Given
        final CreerUstensileScenario.Commande commandeProvided = new CreerUstensileScenario.Commande("Four à micro-ondes");

        // When
        final Ustensile ustensileActual = creerUstensileScenario.executer(commandeProvided);

        // Then
        assertThat(ustensileActual).isNotNull();
        assertThat(ustensileActual.id).isNotBlank();
        assertThat(ustensileActual.nom).isEqualTo("Four à micro-ondes");

        assertThat(ustensileRepository.getById(ustensileActual.id)).isPresent();
    }

    @Test
    void echec_quand_nom_deja_utilise() {
        // Given
        final CreerUstensileScenario.Commande commandeProvided = new CreerUstensileScenario.Commande(ustensileRepository.getAnyUstensile().nom);

        // When - Then
        assertThatThrownBy(() -> creerUstensileScenario.executer(commandeProvided))
                .isInstanceOf(UstensileExisteDejaException.class);
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ArgumentsSource(BlankStringsProvider.class)
    void echec_quand_nom_est_blank(String nomInvalideProvided) {
        // When
        assertThatThrownBy(() -> new CreerUstensileScenario.Commande(nomInvalideProvided))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(" nom ");
    }
}
