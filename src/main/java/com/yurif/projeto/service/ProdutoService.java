
package com.yurif.projeto.service;

import com.yurif.projeto.dao.ProdutoDao;
import com.yurif.projeto.model.Produto;
import com.yurif.projeto.util.FabricaDeDaos;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class ProdutoService {

    private final ProdutoDao produtoDao =
            FabricaDeDaos.getDao(ProdutoDao.class);

    public Produto cadastrar(Produto produto) {

        if (produto == null) {
            throw new IllegalArgumentException("Produto não pode ser nulo.");
        }

        if (produto.getNome() == null || produto.getNome().isBlank()) {
            throw new IllegalArgumentException("Nome do produto obrigatório.");
        }

        if (produto.getPreco() == null ||
                produto.getPreco().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Preço deve ser maior que zero.");
        }

        produto.setNome(produto.getNome().trim());

        if (produtoDao.recuperarPorNome(produto.getNome()).isPresent()) {
            throw new IllegalArgumentException("Já existe um produto com esse nome.");
        }

        return produtoDao.cadastrar(produto);
    }

    public Optional<Produto> recuperar(int id) {
        return produtoDao.recuperar(id);
    }

    public Optional<Produto> recuperarPorNome(String nome) {
        return produtoDao.recuperarPorNome(nome);
    }

    public Optional<Produto> remover(int id) {
        return produtoDao.remover(id);
    }

    public List<Produto> recuperarTodos() {
        return produtoDao.recuperarTodos();
    }

    public boolean vazio() {
        return produtoDao.vazio();
    }
}
