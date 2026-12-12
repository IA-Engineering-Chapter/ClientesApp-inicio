package com.nttdata.clientes.domain.port.in;

import com.nttdata.clientes.domain.model.Cliente;

/** Caso de uso: consultar un cliente por su id. */
public interface ConsultarClienteUseCase {

    Cliente consultar(Long id);
}
