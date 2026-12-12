package com.nttdata.clientes.infrastructure.config;

import com.nttdata.clientes.application.service.ClienteService;
import com.nttdata.clientes.domain.port.out.ClienteRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Conecta los puertos con sus adaptadores: el dominio y la aplicacion no conocen Spring. */
@Configuration
public class BeanConfig {

    @Bean
    public ClienteService clienteService(ClienteRepositoryPort repositorio) {
        return new ClienteService(repositorio);
    }
}
