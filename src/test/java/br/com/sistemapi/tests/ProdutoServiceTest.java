package br.com.sistemapi.tests;

import br.com.sistemapi.model.Produto;
import br.com.sistemapi.service.ProdutoService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ProdutoServiceTest {

    @Test
    public void testCalcularPrecoComDesconto() {
        ProdutoService service = new ProdutoService();
        Produto p = new Produto(1, "Notebook", 3000);

        double resultado = service.calcularPrecoComDesconto(p, 10);

        assertEquals(2700, resultado, 0.001);
    }

    @Test
    public void testDescontoInvalido() {
        ProdutoService service = new ProdutoService();
        Produto p = new Produto(1, "Notebook", 3000);

        assertThrows(IllegalArgumentException.class, () -> {
            service.calcularPrecoComDesconto(p, -5);
        });
    }
}
