package schpapps.recette.db.ecriture.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import schpapps.recette.db.ecriture.model.UtilisateurModel;

/**
 * Le repository JPA des utilisateurs.
 */
@Repository
public interface SpringDataUtilisateurRepository extends JpaRepository<UtilisateurModel, String> {
}
