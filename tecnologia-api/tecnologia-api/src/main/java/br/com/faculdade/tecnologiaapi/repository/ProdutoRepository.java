package br.com.faculdade.tecnologiaapi.repository;

import br.com.faculdade.tecnologiaapi.model.Produto;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ProdutoRepository {

    // Lista em memória — simula o banco de dados
    private final List<Produto> produtos = new ArrayList<>();

    // Gerador automático de código
    private final AtomicLong contadorCodigo = new AtomicLong(1);

    public Produto salvar(Produto produto) {
        produto.setCodigo(contadorCodigo.getAndIncrement());
        produtos.add(produto);
        return produto;
    }

    public List<Produto> listarTodos() {
        return new ArrayList<>(produtos);
    }
}
