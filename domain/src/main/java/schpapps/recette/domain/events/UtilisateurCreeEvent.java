package schpapps.recette.domain.events;

import schpapps.recette.domain.entite.utilisateur.Utilisateur;
import schpapps.recette.domain.enums.AggregateType;
import schpapps.recette.domain.enums.EventType;

import java.time.Instant;
import java.util.UUID;

/**
 * Event représentant la création d'un utilisateur.
 *
 * @param eventId L'identifiant unique de l'événement.
 * @param aggregateId L'identifiant technique de l'utilisateur.
 * @param nom Le nom.
 * @param prenom Le prénom.
 * @param occurredOn La date/heure de création de l'événement.
 */
public record UtilisateurCreeEvent(String eventId,
        String aggregateId,
        String nom,
        String prenom,
        Instant occurredOn) implements DomainEvent {

    /**
     * Constructeur valué.
     *
     * @param aggregateId L'identifiant de l'agrégat (utilisateur).
     * @param nom Le nom de l'utilisateur.
     * @param prenom Le prénom de l'utilisateur.
     */
    public UtilisateurCreeEvent(String aggregateId, String nom, String prenom) {
        this(UUID.randomUUID().toString(), aggregateId, nom, prenom, Instant.now());
    }

    @Override
    public AggregateType aggregateType() {
        return AggregateType.UTILISATEUR;
    }

    @Override
    public EventType eventType() {
        return EventType.UTILISATEUR_CREE;
    }

    /**
     * Génère l'event à partir d'un utilisateur.
     *
     * @param utilisateur L'utilisateur source.
     * @return L'event généré.
     */
    public static UtilisateurCreeEvent from(final Utilisateur utilisateur) {
        return new UtilisateurCreeEvent(utilisateur.id, utilisateur.nom, utilisateur.prenom);
    }
}
