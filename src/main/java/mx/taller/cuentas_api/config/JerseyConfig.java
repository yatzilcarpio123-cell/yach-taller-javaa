package mx.taller.cuentas_api.config;

import mx.taller.cuentas_api.resource.CuentaResource;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JerseyConfig {
    @Bean
    public ResourceConfig resourceConfig() {
        return new ResourceConfig()
                .register(CuentaResource.class);
    }
}
