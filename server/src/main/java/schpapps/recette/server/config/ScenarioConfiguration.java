package schpapps.recette.server.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;
import schpapps.recette.domain.annotation.Scenario;

/**
 * La configuration et la déclaration des scénarios de l'application.
 */
@Configuration
@ComponentScan(basePackages = "schpapps.recette.domain.scenario",
        useDefaultFilters = false,
        includeFilters = @ComponentScan.Filter(type = FilterType.ANNOTATION, classes = Scenario.class))
public class ScenarioConfiguration {
}
