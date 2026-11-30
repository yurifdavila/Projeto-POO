package com.yurif.projeto.dao.Impl;

import com.yurif.projeto.dao.AcomodacaoDao;
import com.yurif.projeto.model.Acomodacao;

import java.util.Optional;

public class AcomodacaoDaoImpl extends DaoGenericoImpl<Acomodacao> implements AcomodacaoDao {
    @Override
    public Optional<Acomodacao> recuperarPorNumero(String numero) {
        return map.values().stream()
                .filter(a -> a.getNumero() != null && a.getNumero().equalsIgnoreCase(numero))
                .findFirst();
    }
}
