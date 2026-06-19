package schpapps.recette.db.adapter.ecriture;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import schpapps.recette.db.ecriture.adapter.UstensileRepositoryAdapter;
import schpapps.recette.db.ecriture.repository.SpringDataUstensileRepository;
import schpapps.recette.domain.entite.ustensile.Ustensile;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Tests du repository des ustensiles.
 */
@DataJpaTest
class UstensileRepositoryAdapterTest {

    @Autowired
    private SpringDataUstensileRepository springDataRepository;

    private UstensileRepositoryAdapter repositoryAdapter;

    @BeforeEach
    void setUp() {
        this.repositoryAdapter = new UstensileRepositoryAdapter(springDataRepository);
    }

    @Test
    void succes_save() {
        // Given
        final Ustensile ustensileProvided = Ustensile.generer("Four");

        // When
        final Ustensile ustensileActual = repositoryAdapter.save(ustensileProvided);

        // Then
        assertThat(ustensileActual).isNotNull();
        assertThat(ustensileActual.id).isEqualTo(ustensileProvided.id);
        assertThat(ustensileActual.nom).isEqualTo("Four");
    }

    @Test
    void succes_findById() {
        // Given
        final Ustensile ustensileProvided = Ustensile.generer("Four");
        repositoryAdapter.save(ustensileProvided);

        // When
        final Optional<Ustensile> ustensileOptionalActual = repositoryAdapter.getById(ustensileProvided.id);

        // Then
        assertThat(ustensileOptionalActual).isPresent();
        final Ustensile ustensileActual = ustensileOptionalActual.get();

        assertThat(ustensileActual.id).isEqualTo(ustensileProvided.id);
        assertThat(ustensileActual.nom).isEqualTo("Four");
    }

    @Test
    void succes_existsById() {
        // Given
        final Ustensile ustensileProvided = Ustensile.generer("Four");
        repositoryAdapter.save(ustensileProvided);

        // When - Then
        assertThat(repositoryAdapter.existsById(ustensileProvided.id)).isTrue();
        assertThat(repositoryAdapter.existsById("toto-goto")).isFalse();
    }
}
