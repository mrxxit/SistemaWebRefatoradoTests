package br.com.sistemapi.controller;

import br.com.sistemapi.model.Cliente;
import br.com.sistemapi.model.Produto;
import br.com.sistemapi.service.ClienteService;
import br.com.sistemapi.service.ProdutoService;

public class MainController {

    private final ClienteService clienteService;
    private final ProdutoService produtoService;

    public MainController() {
        this.clienteService = new ClienteService();
        this.produtoService = new ProdutoService();
    }

    public void executar() {
        // Testando Clientes
        clienteService.cadastrarCliente(new Cliente(1, "Maria", "maria@email.com"));
        clienteService.cadastrarCliente(new Cliente(2, "João", "joao@email.com"));
        System.out.println("Clientes cadastrados: " + clienteService.listarClientes());

        // Testando Produtos
        produtoService.cadastrarProduto(new Produto(1, "Notebook", 3500.0));
        produtoService.cadastrarProduto(new Produto(2, "Mouse", 80.0));
        System.out.println("Produtos cadastrados: " + produtoService.listarProdutos());
    }
}
