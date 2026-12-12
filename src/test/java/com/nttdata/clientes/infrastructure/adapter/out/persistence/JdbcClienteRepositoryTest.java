package com.nttdata.clientes.infrastructure.adapter.out.persistence;

import com.nttdata.clientes.domain.model.Cliente;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.JdbcTest;
import org.springframework.context.annotation.Import;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Comprueba el adaptador JDBC con el esquema y los datos iniciales de H2. */
@JdbcTest
@Import(JdbcClienteRepository.class)
class JdbcClienteRepositoryTest {

    @Autowired
    private JdbcClienteRepository repositorio;

    /** Comprueba la lectura del cliente inicial por su identificador. */
    @Test
    void buscarPorIdDevuelveAnaRojas() {
        Cliente cliente = repositorio.buscarPorId(1L).orElseThrow();

        assertEquals("Ana Rojas", cliente.nombre());
    }

    /** Comprueba que un cliente guardado puede recuperarse por su identificador. */
    @Test
    void guardarPermiteBuscarPorId() {
        Cliente guardado = repositorio.guardar(Cliente.nuevo("Sofia Vega", "sofia.vega@correo.com", "Lima"));

        assertNotNull(guardado.id());
        assertEquals(guardado, repositorio.buscarPorId(guardado.id()).orElseThrow());
    }

    /** Comprueba la busqueda parcial sin distinguir mayusculas. */
    @Test
    void buscarPorNombreDevuelveDosCoincidencias() {
        List<Cliente> clientes = repositorio.buscarPorNombre("ANA");

        assertEquals(2, clientes.size());
        assertTrue(clientes.stream().anyMatch(cliente -> cliente.nombre().equals("Ana Rojas")));
        assertTrue(clientes.stream().anyMatch(cliente -> cliente.nombre().equals("Mariana Soto")));
    }

    /** Comprueba que una entrada con sintaxis SQL se trata como texto. */
    @Test
    void buscarPorNombreNoInterpretaSql() {
        assertEquals(List.of(), repositorio.buscarPorNombre("' OR 1=1 --"));
    }
}