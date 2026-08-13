package schpapps.recette.domain.scenario;

import schpapps.recette.domain.annotation.Scenario;
import schpapps.recette.domain.entite.ustensile.Ustensile;
import schpapps.recette.domain.exception.UstensileExisteDejaException;
import schpapps.recette.domain.ports.repository.UstensileRepository;

/**
 * Scénario de la création d'un ustensile.
 */
@Scenario
public class CreerUstensileScenario {

    private final UstensileRepository ustensileRepository;

    /**
     * Constructeur valué.
     *
     * @param ustensileRepository Le repository des ustensiles.
     */
    public CreerUstensileScenario(final UstensileRepository ustensileRepository) {
        this.ustensileRepository = ustensileRepository;
    }

    /**
     * Commande d'encapsulation des paramètres de la création.
     *
     * @param nom Le nom à donner au nouvel ustensile.
     */
    public record Commande(String nom) {

        /**
         * Constructeur avec validation des données.
         *
         * @param nom Le nom.
         */
        public Commande {
            if (nom == null || nom.isBlank()) {
                throw new IllegalArgumentException("Le nom ne peut pas être vide");
            }
        }
    }

    /**
     * Exécute le scénario de création d'un ustensile.
     *
     * @param commande La commande contenant les données.
     * @return L'ustensile créé.
     */
    public Ustensile executer(final Commande commande) {
        final Ustensile ustensile = Ustensile.generer(commande.nom());

        if (ustensileRepository.existsById(ustensile.id)) {
            throw UstensileExisteDejaException.genererById(ustensile.id);
        }

        return ustensileRepository.save(ustensile);
    }
}
