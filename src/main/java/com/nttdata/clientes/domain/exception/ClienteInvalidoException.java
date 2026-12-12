package com.nttdata.clientes.domain.exception;

/** Los datos del cliente no cumplen las reglas del negocio. */
public class ClienteInvalidoException extends RuntimeException {

    public ClienteInvalidoException(String mensaje) {
        super(mensaje);
    }
}
