package schpapps.recette.server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Classe de démarrage de l'application.
 */
@SpringBootApplication(scanBasePackages = "schpapps.recette")
@EnableScheduling
public class SchpappsRecetteApplication {
    static void main(String[] args) {
        SpringApplication.run(SchpappsRecetteApplication.class, args);
    }
}
