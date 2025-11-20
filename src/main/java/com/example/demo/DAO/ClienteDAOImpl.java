package com.example.demo.DAO;

import com.example.demo.model.Client;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
@Slf4j
@Repository
public class ClienteDAOImpl implements ClienteDAO {
    private JdbcTemplate jdbcTemplate;

    public ClienteDAOImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    @Override
    public Client create(Client client) {

        String sql = """
                insert into client(nombre,direccion,telefono,fecha_nacimiento)
                values(                ?,          ?,       ?,               ?)
                """;

        String[] ids = {"id"};

        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(con -> {

            PreparedStatement ps = con.prepareStatement(sql, ids);

            ps.setString(1, client.getNombre());
            ps.setString(2, client.getDireccion());
            ps.setString(3, client.getTelefono());
            ps.setString(4, client.getFecha_nacimiento());

            return ps;
        }, keyHolder);

        client.setId(keyHolder.getKey().longValue());


        return client;
    }

    @Override
    public Client findCliente(Long id) {

        String sql = """
                Select * from client
                where id = ?
                """;
        Client client = jdbcTemplate.queryForObject(sql, (ResultSet rs, int rowNum) -> Client.builder()
                        .id(rs.getLong("id"))
                        .nombre(rs.getString("nombre"))
                        .direccion(rs.getString("direccion"))
                        .telefono(rs.getString("telefono"))
                        .fecha_nacimiento(rs.getString("fecha_nacimiento"))
                        .build()
                , id);

        return client;

    }

    @Override
    public Client findClientByName(String nombre) {

        String sql = """
                Select * from client
                where nombre = ?
                """;
        Client client = jdbcTemplate.queryForObject(sql, (ResultSet rs, int rowNum) -> Client.builder()
                        .id(rs.getLong("id"))
                        .nombre(rs.getString("nombre"))
                        .direccion(rs.getString("direccion"))
                        .telefono(rs.getString("telefono"))
                        .fecha_nacimiento(rs.getString("fecha_nacimiento"))
                        .build()
                , nombre);

        return client;

    }

    @Override
    public List<Client> getAll() {
        List<Client> clientes = jdbcTemplate.query("""
                
                        Select * from client
   
                    """,
        (rs, rowNum)-> new Client(
                rs.getLong("id"),
                rs.getString("nombre"),
                rs.getString("direccion"),
                rs.getString("telefono"),
                rs.getString("fecha_nacimiento"))
        );

        log.info("Devuel tos {} clientes",clientes.size());
        log.debug("Devuel tos {} clientes",clientes.size());
        return clientes;
    }

    @Override
    public boolean delete(Long id) {

        String sql = "DELETE FROM client WHERE id = ?";
        int filasEliminadas = jdbcTemplate.update(sql, id);
        return filasEliminadas > 0; // Devuelve true si se borró al menos una fila

    }
    @Override
    public void update(Client client,Long id) {

        String sql = """
                update client
                set nombre = ?,
                    direccion = ?,
                    telefono = ?,
                    fecha_nacimiento = ?
                where id = ?
               
                """;


        jdbcTemplate.update(con -> {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, client.getNombre());
            ps.setString(2, client.getDireccion());
            ps.setString(3, client.getTelefono());
            ps.setString(4, client.getFecha_nacimiento());
            ps.setLong(5,id);

            return ps;
        });

    }
}
