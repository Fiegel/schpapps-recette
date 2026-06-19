package schpapps.recette.domain.repository;

import lombok.Getter;
import schpapps.recette.domain.entite.ustensile.Ustensile;
import schpapps.recette.domain.ports.repository.UstensileRepository;

import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Implémentation du repository des Ustensiles pour les tests du domaine.
 */
public class FakeUstensileRepository implements UstensileRepository {

    @Getter
    private final Map<String, Ustensile> ustensileMap;

    public FakeUstensileRepository() {
        ustensileMap = new ConcurrentHashMap<>();

        getTestData().forEach(ustensile -> ustensileMap.put(ustensile.id, ustensile));
    }

    @Override
    public Ustensile save(final Ustensile ustensile) {
        ustensileMap.put(ustensile.id, ustensile);

        return ustensile;
    }

    @Override
    public Optional<Ustensile> getById(final String id) {
        return Optional.ofNullable(ustensileMap.get(id));
    }

    @Override
    public boolean existsById(final String id) {
        return ustensileMap.containsKey(id);
    }

    /**
     * Retourne un ustensile enregistré au hasard.
     *
     * @return Un des ustensiles enregistrés pour les tests en cours.
     */
    public Ustensile getAnyUstensile() {
        return ustensileMap.values().stream().findAny().orElseThrow(() -> new AssertionError("La base de données de test des Ustensiles est vide"));
    }

    private Set<Ustensile> getTestData() {
        final Ustensile cuillere = Ustensile.generer("Cuillère");
        final Ustensile four = Ustensile.generer("Four");

        return Set.of(cuillere, four);
    }
}
