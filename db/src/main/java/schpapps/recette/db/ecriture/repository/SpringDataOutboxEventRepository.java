package schpapps.recette.db.ecriture.repository;

import org.springframework.data.domain.Limit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import schpapps.recette.db.ecriture.model.OutboxEventModel;

import java.util.List;

/**
 * Le repository JPA des événements du domain.
 */
@Repository
public interface SpringDataOutboxEventRepository extends JpaRepository<OutboxEventModel, String> {

    /**
     * Récupère les 50 premiers événements par ordre croissant de date d'occurrence pour un statut donné.
     *
     * @param status Le statut des événements à récupérer.
     * @param limit La taille maximale de la liste à retourner.
     * @return La liste des événements correspondants.
     */
    List<OutboxEventModel> findByStatusOrderByOccurredOnAsc(final OutboxEventModel.OutboxStatus status, final Limit limit);

}
