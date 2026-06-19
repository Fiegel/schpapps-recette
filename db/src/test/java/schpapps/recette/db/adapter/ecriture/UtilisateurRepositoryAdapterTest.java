package schpapps.recette.db.adapter.ecriture;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.test.context.ActiveProfiles;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import schpapps.recette.db.ecriture.adapter.UtilisateurRepositoryAdapter;
import schpapps.recette.db.ecriture.repository.SpringDataUtilisateurRepository;
import schpapps.recette.domain.entite.utilisateur.Utilisateur;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Tests du repository des utilisateurs.
 */
@DataJpaTest
@Testcontainers
@ActiveProfiles("postgres")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class UtilisateurRepositoryAdapterTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16-alpine");

    @Autowired
    private SpringDataUtilisateurRepository springDataRepository;

    private UtilisateurRepositoryAdapter repositoryAdapter;

    @BeforeEach
    void setUp() {
        this.repositoryAdapter = new UtilisateurRepositoryAdapter(springDataRepository);
    }

    @Test
    void succes_save() {
        // Given
        final Utilisateur utilisateurProvided = Utilisateur.generer("Fiegel", "Jérémy");

        // When
        final Utilisateur utilisateurActual = repositoryAdapter.save(utilisateurProvided);

        // Then
        assertThat(utilisateurActual).isNotNull();
        assertThat(utilisateurActual.id).isEqualTo(utilisateurProvided.id);
        assertThat(utilisateurActual.nom).isEqualTo("Fiegel");
        assertThat(utilisateurActual.prenom).isEqualTo("Jérémy");
    }

    @Test
    void succes_findById() {
        // Given
        final Utilisateur utilisateurProvided = Utilisateur.generer("Fiegel", "Jérémy");
        repositoryAdapter.save(utilisateurProvided);

        // When
        final Optional<Utilisateur> utilisateurOptionalActual = repositoryAdapter.getById(utilisateurProvided.id);

        // Then
        assertThat(utilisateurOptionalActual).isPresent();
        final Utilisateur utilisateurActual = utilisateurOptionalActual.get();

        assertThat(utilisateurActual.id).isEqualTo(utilisateurProvided.id);
        assertThat(utilisateurActual.nom).isEqualTo("Fiegel");
        assertThat(utilisateurActual.prenom).isEqualTo("Jérémy");
    }

    @Test
    void succes_existsById() {
        // Given
        final Utilisateur utilisateurProvided = Utilisateur.generer("Fiegel", "Jérémy");
        repositoryAdapter.save(utilisateurProvided);

        // When - Then
        assertThat(repositoryAdapter.existsById(utilisateurProvided.id)).isTrue();
        assertThat(repositoryAdapter.existsById("toto-goto")).isFalse();
    }
}
