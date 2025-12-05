package br.com.sistemapi.dao;

import br.com.sistemapi.model.Cliente;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO implements ICrudDAO<Cliente> {

    private final List<Cliente> clientes = new ArrayList<>();

    @Override
    public void salvar(Cliente c) {
        clientes.add(c);
        System.out.println("Cliente salvo: " + c.getNome());
    }

    @Override
    public void atualizar(Cliente c) {
        System.out.println("Cliente atualizado: " + c.getNome());
    }

    @Override
    public void remover(int id) {
        clientes.removeIf(c -> c.getId() == id);
        System.out.println("Cliente removido com id: " + id);
    }

    @Override
    public List<Cliente> listar() {
        return clientes;
    }
}
