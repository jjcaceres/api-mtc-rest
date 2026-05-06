package pe.edu.galaxy.training.api.mtc.rest.config;

import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.servlet.ServletProperties;
import org.springframework.context.annotation.Configuration;
import pe.edu.galaxy.training.api.mtc.rest.jersey.CentroEvaluacionJerseyRest;
import pe.edu.galaxy.training.api.mtc.rest.jersey.CentroMedicoJerseyRest;
import pe.edu.galaxy.training.api.mtc.rest.jersey.EscuelaJerseyRest;

import jakarta.ws.rs.ApplicationPath;

@Configuration
@ApplicationPath("/jersey")
public class JerseyConfig extends ResourceConfig {

    public JerseyConfig() {
        register(EscuelaJerseyRest.class);
        register(CentroMedicoJerseyRest.class);
        register(CentroEvaluacionJerseyRest.class);
        property(ServletProperties.FILTER_FORWARD_ON_404, true);
    }
}
