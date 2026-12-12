package com.nttdata.clientes;

import com.nttdata.clientes.infrastructure.adapter.in.rest.dto.ClienteResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Map;
import java.util.Objects;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** La aplicacion arranca, crea la base H2 y responde el health check. */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ClientesApplicationTest {

    @Autowired
    private TestRestTemplate rest;

    @Test
    void arrancaYRespondeHealth() {
        ResponseEntity<Map> respuesta = rest.getForEntity("/actuator/health", Map.class);

        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertEquals("UP", respuesta.getBody().get("status"));
    }

    /** Comprueba la busqueda parcial sin distinguir mayusculas contra H2. */
    @Test
    void buscarClientesPorNombre() {
        ResponseEntity<ClienteResponse[]> respuesta =
                rest.getForEntity("/api/clientes?nombre=ANA", ClienteResponse[].class);

        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        ClienteResponse[] clientes = Objects.requireNonNull(respuesta.getBody());
        assertEquals(2, clientes.length);
        assertTrue(Set.of(clientes[0].nombre(), clientes[1].nombre()).equals(Set.of("Ana Rojas", "Mariana Soto")));
    }
}
