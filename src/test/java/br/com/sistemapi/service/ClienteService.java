package br.com.sistemapi.service;

import br.com.sistemapi.dao.ClienteDAO;
import br.com.sistemapi.model.Cliente;
import java.util.List;

public class ClienteService {

    private final ClienteDAO clienteDAO;

    public ClienteService() {
        this.clienteDAO = new ClienteDAO();
    }

    public void cadastrarCliente(Cliente c) {
        if (c.getNome() == null || c.getNome().isEmpty()) {
            System.out.println("Nome inválido!");
            return;
        }
        clienteDAO.salvar(c);
    }

    public List<Cliente> listarClientes() {
        return clienteDAO.listar();
    }
}
