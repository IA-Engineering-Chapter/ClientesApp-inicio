package com.nttdata.clientes.application.service;

import com.nttdata.clientes.domain.exception.ClienteNoEncontradoException;
import com.nttdata.clientes.domain.model.Cliente;
import com.nttdata.clientes.domain.port.out.ClienteRepositoryPort;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/** Prueba unitaria sin Spring: el repositorio es un falso en memoria. */
class ClienteServiceTest {

    private final RepositorioEnMemoria repositorio = new RepositorioEnMemoria();
    private final ClienteService servicio = new ClienteService(repositorio);

    @Test
    void registrarAsignaUnId() {
        Cliente guardado = servicio.registrar(Cliente.nuevo("Ana Rojas", "ana.rojas@correo.com", "Lima"));

        assertEquals(1L, guardado.id());
    }

    @Test
    void consultarDevuelveElClienteGuardado() {
        servicio.registrar(Cliente.nuevo("Ana Rojas", "ana.rojas@correo.com", "Lima"));

        assertEquals("Ana Rojas", servicio.consultar(1L).nombre());
    }

    @Test
    void consultarUnIdQueNoExisteLanzaNoEncontrado() {
        assertThrows(ClienteNoEncontradoException.class, () -> servicio.consultar(99L));
    }

    /** Comprueba que la busqueda devuelve coincidencias y listas vacias. */
    @Test
    void buscarPorNombreDevuelveCoincidencias() {
        Cliente ana = servicio.registrar(Cliente.nuevo("Ana Rojas", "ana.rojas@correo.com", "Lima"));
        servicio.registrar(Cliente.nuevo("Luis Vega", "luis.vega@correo.com", "Lima"));

        assertEquals(List.of(ana), servicio.buscarPorNombre("aNA"));
        assertEquals(List.of(), servicio.buscarPorNombre("inexistente"));
    }

    private static class RepositorioEnMemoria implements ClienteRepositoryPort {

        private final List<Cliente> clientes = new ArrayList<>();

        @Override
        public Cliente guardar(Cliente cliente) {
            Cliente conId = cliente.conId((long) clientes.size() + 1);
            clientes.add(conId);
            return conId;
        }

        @Override
        public Optional<Cliente> buscarPorId(Long id) {
            return clientes.stream().filter(c -> c.id().equals(id)).findFirst();
        }

        @Override
        public List<Cliente> buscarPorNombre(String nombre) {
            return clientes.stream().filter(c -> c.nombre().toLowerCase().contains(nombre.toLowerCase())).toList();
        }
    }
}
