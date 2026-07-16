package schpapps.recette.domain.ports.repository;

import lombok.Getter;
import schpapps.recette.domain.entite.utilisateur.Utilisateur;

import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Implémentation du repository des Utilisateurs pour les tests du domaine.
 */
public class FakeUtilisateurRepository implements UtilisateurRepository {

    @Getter
    private final Map<String, Utilisateur> utilisateurMap;

    public FakeUtilisateurRepository() {
        utilisateurMap = new ConcurrentHashMap<>();

        getTestData().forEach(utilisateur -> utilisateurMap.put(utilisateur.id, utilisateur));
    }

    @Override
    public Utilisateur save(final Utilisateur utilisateur) {
        utilisateurMap.put(utilisateur.id, utilisateur);

        return utilisateur;
    }

    @Override
    public Optional<Utilisateur> getById(final String id) {
        return Optional.ofNullable(utilisateurMap.get(id));
    }

    @Override
    public boolean existsById(final String id) {
        return utilisateurMap.containsKey(id);
    }

    /**
     * Retourne un utilisateur enregistré au hasard.
     *
     * @return Un des utilisateurs enregistrés pour les tests en cours.
     */
    public Utilisateur getAnyUtilisateur() {
        return utilisateurMap.values().stream().findAny().orElseThrow(() -> new AssertionError("La base de données de test des Utilisateurs est vide"));
    }

    private Set<Utilisateur> getTestData() {
        final Utilisateur jeremyFiegel = Utilisateur.generer("Fiegel", "Jérémy");
        final Utilisateur jeanPetit = Utilisateur.generer("Petit", "Jean");

        return Set.of(jeremyFiegel, jeanPetit);
    }
}
