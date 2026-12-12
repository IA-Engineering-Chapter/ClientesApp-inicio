package com.nttdata.clientes.infrastructure.adapter.in.rest.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Cuerpo de POST /api/clientes. Se valida antes de llegar al dominio. */
public record ClienteRequest(
        @NotBlank @Size(max = 80) String nombre,
        @NotBlank @Email @Size(max = 120) String email,
        @NotBlank @Size(max = 60) String ciudad) {
}
