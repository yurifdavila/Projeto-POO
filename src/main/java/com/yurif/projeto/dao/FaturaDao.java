
package com.yurif.projeto.dao;

import com.yurif.projeto.model.Fatura;

import java.util.Optional;

public interface FaturaDao extends DaoGenerico<Fatura> {

    Optional<Fatura> recuperarPorHospedagemId(int hospedagemId);

}
