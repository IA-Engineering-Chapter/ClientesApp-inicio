package com.nttdata.clientes.domain.exception;

/** No hay un cliente con el id pedido. */
public class ClienteNoEncontradoException extends RuntimeException {

    public ClienteNoEncontradoException(Long id) {
        super("No existe el cliente " + id);
    }
}
