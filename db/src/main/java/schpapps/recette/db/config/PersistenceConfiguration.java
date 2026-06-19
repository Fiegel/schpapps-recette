package schpapps.recette.db.config;

import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * La configuration de la persistence / JPA.
 */
@Configuration
@EnableJpaRepositories(basePackages = "schpapps.recette.db") // On cible précisément le module DB
@EntityScan(basePackages = "schpapps.recette.db")
public class PersistenceConfiguration {
}
