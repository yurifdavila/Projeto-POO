package com.yurif.projeto.dao;

import com.yurif.projeto.model.Hospedagem;

import java.util.List;

public interface HospedagemDao extends DaoGenerico<Hospedagem> {
    List<Hospedagem> recuperarPorClienteCpf(String cpf);
    List<Hospedagem> recuperarPorAcomodacaoId(int acomodacaoId);
    List<Hospedagem> recuperarAbertas();
}