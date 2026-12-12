package com.nttdata.clientes.infrastructure.adapter.in.rest;

import com.nttdata.clientes.application.service.ClienteService;
import com.nttdata.clientes.domain.exception.ClienteNoEncontradoException;
import com.nttdata.clientes.domain.model.Cliente;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/** Solo la capa web: el servicio es un mock (implementa todos los casos de uso). */
@WebMvcTest(ClienteController.class)
class ClienteControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockBean
    private ClienteService servicio;

    @Test
    void registrarDevuelve201ConLocation() throws Exception {
        when(servicio.registrar(any())).thenReturn(new Cliente(5L, "Sofia Vega", "sofia.vega@correo.com", "Lima"));

        mvc.perform(post("/api/clientes").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nombre\":\"Sofia Vega\",\"email\":\"sofia.vega@correo.com\",\"ciudad\":\"Lima\"}"))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/api/clientes/5"))
                .andExpect(jsonPath("$.id").value(5));
    }

    @Test
    void registrarConDatosInvalidosDevuelve400() throws Exception {
        mvc.perform(post("/api/clientes").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nombre\":\"\",\"email\":\"no-es-correo\",\"ciudad\":\"Lima\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.title").value("Datos invalidos"));
    }

    @Test
    void consultarDevuelve200() throws Exception {
        when(servicio.consultar(1L)).thenReturn(new Cliente(1L, "Ana Rojas", "ana.rojas@correo.com", "Lima"));

        mvc.perform(get("/api/clientes/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Ana Rojas"));
    }

    @Test
    void consultarUnIdQueNoExisteDevuelve404() throws Exception {
        when(servicio.consultar(99L)).thenThrow(new ClienteNoEncontradoException(99L));

        mvc.perform(get("/api/clientes/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.title").value("Cliente no encontrado"));
    }

            /** Comprueba la respuesta de busqueda con y sin coincidencias. */
            @Test
            void buscarDevuelveClientes() throws Exception {
            when(servicio.buscarPorNombre("Ana"))
                .thenReturn(List.of(new Cliente(1L, "Ana Rojas", "ana.rojas@correo.com", "Lima")));
            when(servicio.buscarPorNombre("nadie")).thenReturn(List.of());

            mvc.perform(get("/api/clientes").param("nombre", "Ana"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nombre").value("Ana Rojas"));
            mvc.perform(get("/api/clientes").param("nombre", "nadie"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
            }

            /** Comprueba los limites y la obligatoriedad del parametro nombre. */
            @Test
            void buscarValidaNombre() throws Exception {
            mvc.perform(get("/api/clientes"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.title").value("Parametro invalido"));
            for (String nombre : List.of("", " ", "a", "a".repeat(51))) {
                mvc.perform(get("/api/clientes").param("nombre", nombre))
                    .andExpect(status().isBadRequest())
                    .andExpect(jsonPath("$.title").value("Parametro invalido"));
            }
            for (String nombre : List.of("ab", "a".repeat(50))) {
                mvc.perform(get("/api/clientes").param("nombre", nombre))
                    .andExpect(status().isOk());
            }
            }
}
