package com.nttdata.clientes.domain.model;

import com.nttdata.clientes.domain.exception.ClienteInvalidoException;

import java.util.regex.Pattern;

/** Cliente registrado. Las reglas se validan al crearlo: no puede existir un Cliente invalido. */
public record Cliente(Long id, String nombre, String email, String ciudad) {

    private static final Pattern EMAIL = Pattern.compile("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$");

    public Cliente {
        if (nombre == null || nombre.isBlank() || nombre.length() > 80) {
            throw new ClienteInvalidoException("El nombre debe tener entre 1 y 80 caracteres");
        }
        if (email == null || email.length() > 120 || !EMAIL.matcher(email).matches()) {
            throw new ClienteInvalidoException("El email no tiene un formato valido");
        }
        if (ciudad == null || ciudad.isBlank() || ciudad.length() > 60) {
            throw new ClienteInvalidoException("La ciudad debe tener entre 1 y 60 caracteres");
        }
        nombre = nombre.trim();
        email = email.toLowerCase();
        ciudad = ciudad.trim();
    }

    /** Cliente nuevo: el id lo asigna la base de datos al guardarlo. */
    public static Cliente nuevo(String nombre, String email, String ciudad) {
        return new Cliente(null, nombre, email, ciudad);
    }

    public Cliente conId(Long nuevoId) {
        return new Cliente(nuevoId, nombre, email, ciudad);
    }
}
