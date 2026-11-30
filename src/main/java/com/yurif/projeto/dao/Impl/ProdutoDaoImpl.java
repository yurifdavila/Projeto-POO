package com.yurif.projeto.dao.Impl;

import com.yurif.projeto.dao.ProdutoDao;
import com.yurif.projeto.model.Produto;

import java.util.Optional;

public class ProdutoDaoImpl extends DaoGenericoImpl<Produto> implements ProdutoDao {
    @Override
    public Optional<Produto> recuperarPorNome(String nome) {
        return map.values().stream()
                .filter(p -> p.getNome() != null && p.getNome().equalsIgnoreCase(nome))
                .findFirst();
    }
}