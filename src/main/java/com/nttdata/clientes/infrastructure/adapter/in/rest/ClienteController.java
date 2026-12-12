package com.nttdata.clientes.infrastructure.adapter.in.rest;

import com.nttdata.clientes.domain.model.Cliente;
import com.nttdata.clientes.domain.port.in.BuscarClientesUseCase;
import com.nttdata.clientes.domain.port.in.ConsultarClienteUseCase;
import com.nttdata.clientes.domain.port.in.RegistrarClienteUseCase;
import com.nttdata.clientes.infrastructure.adapter.in.rest.dto.ClienteRequest;
import com.nttdata.clientes.infrastructure.adapter.in.rest.dto.ClienteResponse;
import com.nttdata.clientes.infrastructure.adapter.in.rest.mapper.ClienteMapper;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

/** API REST de clientes. Solo usa los casos de uso (domain/port/in), nunca el repositorio. */
@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final RegistrarClienteUseCase registrarCliente;
    private final ConsultarClienteUseCase consultarCliente;
    private final BuscarClientesUseCase buscarClientes;

    public ClienteController(RegistrarClienteUseCase registrarCliente,
                             ConsultarClienteUseCase consultarCliente,
                             BuscarClientesUseCase buscarClientes) {
        this.registrarCliente = registrarCliente;
        this.consultarCliente = consultarCliente;
        this.buscarClientes = buscarClientes;
    }

    @PostMapping
    public ResponseEntity<ClienteResponse> registrar(@Valid @RequestBody ClienteRequest request) {
        Cliente cliente = registrarCliente.registrar(ClienteMapper.toDomain(request));
        return ResponseEntity.created(URI.create("/api/clientes/" + cliente.id()))
                .body(ClienteMapper.toResponse(cliente));
    }

    @GetMapping("/{id}")
    public ClienteResponse consultar(@PathVariable("id") Long id) {
        return ClienteMapper.toResponse(consultarCliente.consultar(id));
    }

    /** Devuelve los clientes cuyo nombre coincide con el texto indicado. */
    @GetMapping
    public List<ClienteResponse> buscar(@RequestParam("nombre") @NotBlank @Size(min = 2, max = 50) String nombre) {
        return buscarClientes.buscarPorNombre(nombre).stream().map(ClienteMapper::toResponse).toList();
    }
}
