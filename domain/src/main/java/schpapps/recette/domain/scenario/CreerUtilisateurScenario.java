package schpapps.recette.domain.scenario;

import schpapps.recette.domain.annotation.Scenario;
import schpapps.recette.domain.entite.utilisateur.Utilisateur;
import schpapps.recette.domain.events.UtilisateurCreeEvent;
import schpapps.recette.domain.ports.publisher.UtilisateurEventPublisher;
import schpapps.recette.domain.ports.repository.UtilisateurRepository;

/**
 * Scénario de la création d'un utilisateur.
 */
@Scenario
public class CreerUtilisateurScenario {

    private final UtilisateurRepository utilisateurRepository;

    private final UtilisateurEventPublisher utilisateurEventPublisher;

    /**
     * Constructeur valué.
     *
     * @param utilisateurRepository Le repository des utilisateurs.
     * @param utilisateurEventPublisher Le publisher des événements liés aux utilisateurs.
     */
    public CreerUtilisateurScenario(final UtilisateurRepository utilisateurRepository, final UtilisateurEventPublisher utilisateurEventPublisher) {
        this.utilisateurRepository = utilisateurRepository;
        this.utilisateurEventPublisher = utilisateurEventPublisher;
    }

    /**
     * Commande d'encapsulation des paramètres de la création.
     *
     * @param nom Le nom.
     * @param prenom Le prénom.
     */
    public record Commande(String nom, String prenom) {

        /**
         * Constructeur avec validation des données.
         *
         * @param nom    Le nom.
         * @param prenom Le prénom.
         */
        public Commande {
            if (nom == null || nom.isBlank()) {
                throw new IllegalArgumentException("Le nom ne peut pas être vide");
            }

            if (prenom == null || prenom.isBlank()) {
                throw new IllegalArgumentException("Le prénom ne peut pas être vide");
            }
        }
    }

    /**
     * Exécute le scénario de création d'un utilisateur.
     *
     * @param commande La commande contenant les données.
     * @return L'utilisateur créé.
     */
    public Utilisateur executer(final Commande commande) {
        final Utilisateur utilisateurToSave = Utilisateur.generer(commande.nom(), commande.prenom());

        final Utilisateur utilisateurSaved = utilisateurRepository.save(utilisateurToSave);

        final UtilisateurCreeEvent utilisateurCreeEvent = UtilisateurCreeEvent.from(utilisateurSaved);
        utilisateurEventPublisher.publier(utilisateurCreeEvent);

        return utilisateurSaved;
    }
}
