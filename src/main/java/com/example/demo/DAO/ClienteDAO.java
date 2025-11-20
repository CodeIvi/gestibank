package com.example.demo.DAO;

import com.example.demo.model.Client;

import java.util.List;

public interface ClienteDAO {
    public Client create(Client client);
    public List<Client> getAll();
    public Client findCliente(Long id);
    public Client findClientByName(String nombre);
    public boolean delete(Long id);
    public void update(Client client,Long id);

}
