package mx.taller.cuentas_api.config;

import mx.taller.cuentas_api.exception.mapper.RecursoNoEncontradoExceptionMapper;
import mx.taller.cuentas_api.exception.mapper.ReglaNegocioExceptionMapper;
import mx.taller.cuentas_api.resource.BeneficiarioResource;
import mx.taller.cuentas_api.resource.CuentaResource;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JerseyConfig {

    @Bean
    public ResourceConfig resourceConfig() {
        return new ResourceConfig()
                .register(CuentaResource.class)
                .register(BeneficiarioResource.class)
                .register(RecursoNoEncontradoExceptionMapper.class)
                .register(ReglaNegocioExceptionMapper.class);
    }
}