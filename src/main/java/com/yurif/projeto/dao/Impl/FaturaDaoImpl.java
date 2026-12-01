
package com.yurif.projeto.dao.Impl;

import com.yurif.projeto.dao.FaturaDao;
import com.yurif.projeto.model.Fatura;

import java.util.Optional;

public class FaturaDaoImpl
        extends DaoGenericoImpl<Fatura>
        implements FaturaDao {

    @Override
    public Optional<Fatura> recuperarPorHospedagemId(int hospedagemId) {

        return map.values().stream()
                .filter(f -> f.getHospedagem() != null
                        && f.getHospedagem().getId() == hospedagemId)
                .findFirst();
    }
}
