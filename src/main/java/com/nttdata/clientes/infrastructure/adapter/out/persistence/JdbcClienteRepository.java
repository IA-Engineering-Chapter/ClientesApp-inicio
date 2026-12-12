package com.nttdata.clientes.infrastructure.adapter.out.persistence;

import com.nttdata.clientes.domain.model.Cliente;
import com.nttdata.clientes.domain.port.out.ClienteRepositoryPort;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Adaptador JDBC del puerto ClienteRepositoryPort: aqui vive el SQL (tabla clientes de schema.sql). */
@Repository
public class JdbcClienteRepository implements ClienteRepositoryPort {

    private static final String COLUMNAS = "id, nombre, email, ciudad";
    private static final String POR_ID = "SELECT " + COLUMNAS + " FROM clientes WHERE id = ?";

    // Convierte cada fila de la tabla en un Cliente (record: no tiene setters)
    private static final RowMapper<Cliente> MAPPER = (rs, fila) -> new Cliente(
            rs.getLong("id"),
            rs.getString("nombre"),
            rs.getString("email"),
            rs.getString("ciudad"));

    private final JdbcTemplate jdbc;
    private final SimpleJdbcInsert insertar;

    public JdbcClienteRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
        this.insertar = new SimpleJdbcInsert(jdbc)
                .withTableName("clientes")
                .usingGeneratedKeyColumns("id");
    }

    @Override
    public Cliente guardar(Cliente cliente) {
        Number id = insertar.executeAndReturnKey(Map.of(
                "nombre", cliente.nombre(),
                "email", cliente.email(),
                "ciudad", cliente.ciudad()));
        return cliente.conId(id.longValue());
    }

    @Override
    public Optional<Cliente> buscarPorId(Long id) {
        return jdbc.query(POR_ID, MAPPER, id).stream().findFirst();
    }

    @Override
    public List<Cliente> buscarPorNombre(String nombre) {
        String sql = "SELECT " + COLUMNAS + " FROM clientes WHERE LOWER(nombre) LIKE LOWER(?)";
        return jdbc.query(sql, MAPPER, "%" + nombre + "%");
    }
}
