package com.nttdata.clientes.infrastructure.adapter.in.rest.mapper;

import com.nttdata.clientes.domain.model.Cliente;
import com.nttdata.clientes.infrastructure.adapter.in.rest.dto.ClienteRequest;
import com.nttdata.clientes.infrastructure.adapter.in.rest.dto.ClienteResponse;

/** Convierte entre los DTO de la API y el modelo del dominio. */
public final class ClienteMapper {

    private ClienteMapper() {
    }

    public static Cliente toDomain(ClienteRequest request) {
        return Cliente.nuevo(request.nombre(), request.email(), request.ciudad());
    }

    public static ClienteResponse toResponse(Cliente cliente) {
        return new ClienteResponse(cliente.id(), cliente.nombre(), cliente.email(), cliente.ciudad());
    }
}
