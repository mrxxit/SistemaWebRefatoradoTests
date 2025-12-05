package br.com.sistemapi.dao;

import br.com.sistemapi.model.Produto;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO implements ICrudDAO<Produto> {

    private final List<Produto> produtos = new ArrayList<>();

    @Override
    public void salvar(Produto p) {
        produtos.add(p);
        System.out.println("Produto salvo: " + p.getNome());
    }

    @Override
    public void atualizar(Produto p) {
        System.out.println("Produto atualizado: " + p.getNome());
    }

    @Override
    public void remover(int id) {
        produtos.removeIf(p -> p.getId() == id);
        System.out.println("Produto removido com id: " + id);
    }

    @Override
    public List<Produto> listar() {
        return produtos;
    }
}
