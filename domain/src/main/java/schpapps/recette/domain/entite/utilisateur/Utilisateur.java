package schpapps.recette.domain.entite.utilisateur;

import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.UUID;

/**
 * Un utilisateur de l'application.
 */
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString
public class Utilisateur {

    private static final String PREFIXE_ID = "util-";

    @EqualsAndHashCode.Include
    public final String id;

    public final String nom;

    public final String prenom;

    /**
     * Constructeur valué.
     *
     * @param id L'identifiant technique.
     * @param nom Le nom.
     * @param prenom Le prénom.
     */
    public Utilisateur(final String id, final String nom, final String prenom) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
    }

    /**
     * Crée un utilisateur avec un identifiant technique généré (util-UUID).
     *
     * @param nom Le nom.
     * @param prenom Le prénom.
     * @return Le nouvel utilisateur.
     */
    public static Utilisateur generer(final String nom, final String prenom) {
        final String idGenere = PREFIXE_ID + UUID.randomUUID();

        return new Utilisateur(idGenere, nom, prenom);
    }
}
