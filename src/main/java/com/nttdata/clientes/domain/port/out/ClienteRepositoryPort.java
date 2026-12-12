package com.nttdata.clientes.domain.port.out;

import com.nttdata.clientes.domain.model.Cliente;

import java.util.List;
import java.util.Optional;

/** Lo que el negocio necesita de la base de datos. No sabe de SQL: eso lo hace el adaptador. */
public interface ClienteRepositoryPort {

    Cliente guardar(Cliente cliente);

    Optional<Cliente> buscarPorId(Long id);

    List<Cliente> buscarPorNombre(String nombre);
}
