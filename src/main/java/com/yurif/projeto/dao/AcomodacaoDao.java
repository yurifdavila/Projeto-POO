package com.yurif.projeto.dao;

import com.yurif.projeto.model.Acomodacao;

import java.util.Optional;

public interface AcomodacaoDao extends DaoGenerico<Acomodacao> {
    Optional<Acomodacao> recuperarPorNumero(String numero);
}