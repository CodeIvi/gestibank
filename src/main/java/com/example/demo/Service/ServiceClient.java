package com.example.demo.Service;

import com.example.demo.DAO.ClienteDAO;
import com.example.demo.model.Client;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ServiceClient {
    private ClienteDAO clienteDAO;

    public ServiceClient(ClienteDAO clienteDAO){
        this.clienteDAO = clienteDAO;
    }

    public Client findCLient(Long id){
        return clienteDAO.findCliente(id);

    }
    public Client findCLientByName(String nombre){
        return clienteDAO.findClientByName(nombre);

    }


    public List<Client> listaClientes(){
        return clienteDAO.getAll();
    }

    public List<Client> listarPorNombre(String nombre){
        List<Client> lista = clienteDAO.getAll();

        List<Client> listaFiltrada = lista.stream().filter(c->c.getNombre().equalsIgnoreCase(nombre)).toList();

        return  listaFiltrada;
    }

    public Client create(Client client){
        return clienteDAO.create(client);
    }

    public void borrarCliente(Long id){
        clienteDAO.delete(id);
    }

    public void update(Client client,Long id){
        clienteDAO.update(client,id);
    }

}
