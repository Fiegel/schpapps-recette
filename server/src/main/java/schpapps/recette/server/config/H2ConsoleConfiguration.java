package schpapps.recette.server.config;

import jakarta.servlet.Servlet;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class H2ConsoleConfiguration {

    @Bean
    public ServletRegistrationBean<Servlet> h2ConsoleServletRegistration() {
        // On instancie la Servlet H2 via l'API standard de H2 compatible Jakarta
        Servlet h2Servlet = new org.h2.server.web.JakartaWebServlet();

        ServletRegistrationBean<Servlet> registrationBean = new ServletRegistrationBean<>(h2Servlet);
        registrationBean.addUrlMappings("/h2-console/*");
        return registrationBean;
    }
}
