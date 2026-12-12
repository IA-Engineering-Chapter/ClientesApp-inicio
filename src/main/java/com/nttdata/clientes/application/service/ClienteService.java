package com.nttdata.clientes.application.service;

import com.nttdata.clientes.domain.exception.ClienteNoEncontradoException;
import com.nttdata.clientes.domain.model.Cliente;
import com.nttdata.clientes.domain.port.in.BuscarClientesUseCase;
import com.nttdata.clientes.domain.port.in.ConsultarClienteUseCase;
import com.nttdata.clientes.domain.port.in.RegistrarClienteUseCase;
import com.nttdata.clientes.domain.port.out.ClienteRepositoryPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

/** Casos de uso de clientes. Sin Spring: se registra como @Bean en BeanConfig. */
public class ClienteService implements RegistrarClienteUseCase, ConsultarClienteUseCase, BuscarClientesUseCase {

    private static final Logger log = LoggerFactory.getLogger(ClienteService.class);

    private final ClienteRepositoryPort repositorio;

    public ClienteService(ClienteRepositoryPort repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public Cliente registrar(Cliente cliente) {
        Cliente guardado = repositorio.guardar(cliente);
        log.info("cliente registrado id={}", guardado.id());
        return guardado;
    }

    @Override
    public Cliente consultar(Long id) {
        return repositorio.buscarPorId(id).orElseThrow(() -> new ClienteNoEncontradoException(id));
    }

    @Override
    public List<Cliente> buscarPorNombre(String nombre) {
        return repositorio.buscarPorNombre(nombre);
    }
}
