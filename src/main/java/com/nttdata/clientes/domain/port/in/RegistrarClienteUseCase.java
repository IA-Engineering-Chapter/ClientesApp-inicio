package com.nttdata.clientes.domain.port.in;

import com.nttdata.clientes.domain.model.Cliente;

/** Caso de uso: registrar un cliente nuevo. */
public interface RegistrarClienteUseCase {

    Cliente registrar(Cliente cliente);
}
