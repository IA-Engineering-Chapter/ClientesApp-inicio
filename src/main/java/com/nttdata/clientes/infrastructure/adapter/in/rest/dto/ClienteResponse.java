package com.nttdata.clientes.infrastructure.adapter.in.rest.dto;

/** Lo que la API devuelve de un cliente. */
public record ClienteResponse(Long id, String nombre, String email, String ciudad) {
}
