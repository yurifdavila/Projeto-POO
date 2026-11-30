package com.yurif.projeto.dao.Impl;

import com.yurif.projeto.dao.HospedagemDao;
import com.yurif.projeto.model.Hospedagem;

import java.util.List;

public class HospedagemDaoImpl extends DaoGenericoImpl<Hospedagem> implements HospedagemDao {
    @Override
    public List<Hospedagem> recuperarPorClienteCpf(String cpf) {
        return map.values().stream()
                .filter(h -> h.getCliente() != null
                        && cpf != null
                        && cpf.equals(h.getCliente().getCpf()))
                .toList();
    }

    @Override
    public List<Hospedagem> recuperarPorAcomodacaoId(int acomodacaoId) {
        return map.values().stream()
                .filter(h -> h.getAcomodacao() != null
                        && h.getAcomodacao().getId() == acomodacaoId)
                .toList();
    }

    @Override
    public List<Hospedagem> recuperarAbertas() {
        return map.values().stream()
                .filter(h -> h.getSaidaReal() == null && h.getFatura() == null)
                .toList();
    }
}