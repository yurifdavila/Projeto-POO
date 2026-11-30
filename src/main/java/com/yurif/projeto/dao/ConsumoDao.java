package com.yurif.projeto.dao;

import com.yurif.projeto.model.Consumo;

import java.util.List;

public interface ConsumoDao extends DaoGenerico<Consumo> {
    List<Consumo> recuperarPorHospedagemId(int hospedagemId);
}
