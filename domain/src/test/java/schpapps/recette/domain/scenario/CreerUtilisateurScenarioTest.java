package schpapps.recette.domain.scenario;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import schpapps.recette.domain.entite.utilisateur.Utilisateur;
import schpapps.recette.domain.events.UtilisateurCreeEvent;
import schpapps.recette.domain.ports.publisher.FakeUtilisateurEventPublisher;
import schpapps.recette.domain.ports.repository.FakeUtilisateurRepository;
import schpapps.recette.domain.provider.BlankStringsProvider;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

/**
 * Test du scénario de la création d'un utilisateur.
 */
class CreerUtilisateurScenarioTest {

    private FakeUtilisateurRepository utilisateurRepository;

    private FakeUtilisateurEventPublisher utilisateurEventPublisher;

    private CreerUtilisateurScenario creerUtilisateurScenario;

    @BeforeEach
    void setUp() {
        this.utilisateurRepository = new FakeUtilisateurRepository();
        this.utilisateurEventPublisher = new FakeUtilisateurEventPublisher();
        this.creerUtilisateurScenario = new CreerUtilisateurScenario(utilisateurRepository, utilisateurEventPublisher);
    }

    @Test
    void succes_quand_tout_est_valide() {
        // Given
        final CreerUtilisateurScenario.Commande commandeProvided = new CreerUtilisateurScenario.Commande("Doe", "John");

        // When
        final Utilisateur utilisateurActual = creerUtilisateurScenario.executer(commandeProvided);

        // Then
        assertThat(utilisateurActual).isNotNull();
        assertThat(utilisateurActual.id).isNotBlank();
        assertThat(utilisateurActual.nom).isEqualTo("Doe");
        assertThat(utilisateurActual.prenom).isEqualTo("John");

        assertThat(utilisateurRepository.getById(utilisateurActual.id)).isPresent();

        final List<UtilisateurCreeEvent> utilisateurCreeEventListActual = utilisateurEventPublisher.getUtilisateurCreeEventList();
        assertThat(utilisateurCreeEventListActual).hasSize(1);
        final UtilisateurCreeEvent eventActual = utilisateurCreeEventListActual.getFirst();
        assertThat(eventActual.id()).isEqualTo(utilisateurActual.id);
        assertThat(eventActual.nom()).isEqualTo("Doe");
        assertThat(eventActual.prenom()).isEqualTo("John");
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ArgumentsSource(BlankStringsProvider.class)
    void echec_quand_nom_est_blank(String nomInvalideProvided) {
        // When
        assertThatThrownBy(() -> new CreerUtilisateurScenario.Commande(nomInvalideProvided, "John"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(" nom ");
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ArgumentsSource(BlankStringsProvider.class)
    void echec_quand_prenom_est_blank(String prenomInvalideProvided) {
        // When
        assertThatThrownBy(() -> new CreerUtilisateurScenario.Commande("Doe", prenomInvalideProvided))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(" prénom ");
    }
}
