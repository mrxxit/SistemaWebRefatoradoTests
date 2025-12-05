package br.com.sistemapi.service;

import br.com.sistemapi.dao.ProdutoDAO;
import br.com.sistemapi.model.Produto;
import java.util.List;

public class ProdutoService {

    private final ProdutoDAO produtoDAO;

    public ProdutoService() {
        this.produtoDAO = new ProdutoDAO();
    }

    public void cadastrarProduto(Produto p) {
        if (p.getPreco() <= 0) {
            System.out.println("Preço inválido!");
            return;
        }
        produtoDAO.salvar(p);
    }

    public List<Produto> listarProdutos() {
        return produtoDAO.listar();
    }
    
    public double calcularPrecoComDesconto(Produto p, double percentual) {
        if (percentual < 0 || percentual > 100) {
            throw new IllegalArgumentException("Percentual inválido!");
        }
        return p.getPreco() - (p.getPreco() * (percentual / 100));
    }
}
