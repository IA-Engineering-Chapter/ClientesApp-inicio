package com.nttdata.clientes.domain.port.in;

import com.nttdata.clientes.domain.model.Cliente;

import java.util.List;

/** Caso de uso: buscar clientes por nombre. */
public interface BuscarClientesUseCase {

    List<Cliente> buscarPorNombre(String nombre);
}