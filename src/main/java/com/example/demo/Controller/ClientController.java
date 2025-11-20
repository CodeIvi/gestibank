package com.example.demo.Controller;

import com.example.demo.DAO.ClienteDAO;
import com.example.demo.Service.ServiceClient;
import com.example.demo.model.Client;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Locale;

@Controller
public class ClientController {
    private ServiceClient serviceClient;

    public ClientController(ServiceClient serviceClient){
        this.serviceClient = serviceClient;
    }

    @GetMapping("/gestibank")
    public String gestionClientes(Model model, @ModelAttribute Client client){
        List<Client> clientes = serviceClient.listaClientes();

        Client cliente = new Client();
        model.addAttribute("clientes",clientes);
        model.addAttribute("nuevoCliente",cliente);

        return "gestibank";

    }

    @PostMapping("/gestibank")
    public String gestionClientesPost(Model model, @ModelAttribute Client client, @RequestParam(value = "buscarnombre",required = false) String buscarnombre,@RequestParam(value = "id",required = false) Long borrarId){
        List<Client> listaClientes = serviceClient.listaClientes();
        Client nuevo = new Client();

        if(client.getNombre() != null && !client.getNombre().isBlank()) {
            Client nuevoCliente = Client.builder().nombre(client.getNombre()).direccion(client.getDireccion())
                    .telefono(client.getTelefono()).fecha_nacimiento(client.getFecha_nacimiento()).build();

            serviceClient.create(nuevoCliente);
            listaClientes = serviceClient.listaClientes();
            model.addAttribute("creado", "Se ha añadido un nuevo cliente");
            model.addAttribute("clientes", listaClientes);
            model.addAttribute("nuevoCliente", nuevo);

        }
        if(buscarnombre != null) {
            List<Client> listFiltrada = serviceClient.listarPorNombre(buscarnombre);
            if (listFiltrada.size()>2) {
                    model.addAttribute("clientes", listFiltrada);
                    model.addAttribute("nuevoCliente", nuevo);
                } else {
                    Client cliente = serviceClient.findCLientByName(buscarnombre);
                    model.addAttribute("client", cliente);
                    return "datoscliente";
                }
        }

        if(borrarId != null){
            serviceClient.borrarCliente(borrarId);
            listaClientes = serviceClient.listaClientes();
            model.addAttribute("clientes", listaClientes);
            model.addAttribute("nuevoCliente", nuevo);

        }


        return "gestibank";
    }



    @GetMapping("/datoscliente")
    public String datosclienteGet(Model model, @ModelAttribute Client client,@RequestParam(value = "id",required = false) Long id){

        Client cliente =serviceClient.findCLient(id);


        model.addAttribute("client", cliente);

        return "datoscliente";
    }

    @PostMapping("/datoscliente")
    public String datosclientesPost(Model model,@ModelAttribute Client client){
        serviceClient.update(client,client.getId());
        Client nuevo = new Client();

        List<Client> listActualizada = serviceClient.listaClientes();

        model.addAttribute("clientes",listActualizada);
        model.addAttribute("nuevoCliente", nuevo);

        return "gestibank";
    }


}
