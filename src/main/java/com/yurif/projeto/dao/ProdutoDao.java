package com.yurif.projeto.dao;

import com.yurif.projeto.model.Produto;

import java.util.Optional;

public interface ProdutoDao extends DaoGenerico<Produto> {
    Optional<Produto> recuperarPorNome(String nome);
}
