package schpapps.recette.db.ecriture.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import schpapps.recette.db.ecriture.model.UstensileModel;

/**
 * Le repository JPA des ustensiles.
 */
@Repository
public interface SpringDataUstensileRepository extends JpaRepository<UstensileModel, String> {
}
