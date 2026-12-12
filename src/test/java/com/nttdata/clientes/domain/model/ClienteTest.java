package com.nttdata.clientes.domain.model;

import com.nttdata.clientes.domain.exception.ClienteInvalidoException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ClienteTest {

    @Test
    void creaUnClienteValidoYGuardaElEmailEnMinusculas() {
        Cliente cliente = Cliente.nuevo(" Ana Rojas ", "Ana.Rojas@Correo.com", "Lima");

        assertNull(cliente.id());
        assertEquals("Ana Rojas", cliente.nombre());
        assertEquals("ana.rojas@correo.com", cliente.email());
    }

    @Test
    void rechazaUnNombreVacio() {
        assertThrows(ClienteInvalidoException.class, () -> Cliente.nuevo(" ", "ana@correo.com", "Lima"));
    }

    @Test
    void rechazaUnEmailSinFormato() {
        assertThrows(ClienteInvalidoException.class, () -> Cliente.nuevo("Ana", "no-es-correo", "Lima"));
    }

    @Test
    void rechazaUnaCiudadVacia() {
        assertThrows(ClienteInvalidoException.class, () -> Cliente.nuevo("Ana", "ana@correo.com", ""));
    }
}
