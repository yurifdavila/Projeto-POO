
package com.yurif.projeto.service;

import com.yurif.projeto.dao.AcomodacaoDao;
import com.yurif.projeto.model.Acomodacao;
import com.yurif.projeto.util.FabricaDeDaos;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class AcomodacaoService {

    private final AcomodacaoDao acomodacaoDao =
            FabricaDeDaos.getDao(AcomodacaoDao.class);

    public Acomodacao cadastrar(Acomodacao acomodacao) {

        if (acomodacao == null) {
            throw new IllegalArgumentException("Acomodação não pode ser nula.");
        }

        if (acomodacao.getNumero() == null ||
                acomodacao.getNumero().isBlank()) {
            throw new IllegalArgumentException("Número da acomodação obrigatório.");
        }

        if (acomodacao.getPrecoDiaria() == null ||
                acomodacao.getPrecoDiaria().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Preço da diária deve ser maior que zero.");
        }

        acomodacao.setNumero(acomodacao.getNumero().trim());

        if (acomodacaoDao.recuperarPorNumero(acomodacao.getNumero()).isPresent()) {
            throw new IllegalArgumentException("Já existe uma acomodação com esse número.");
        }

        return acomodacaoDao.cadastrar(acomodacao);
    }

    public Optional<Acomodacao> recuperar(int id) {
        return acomodacaoDao.recuperar(id);
    }

    public Optional<Acomodacao> recuperarPorNumero(String numero) {
        return acomodacaoDao.recuperarPorNumero(numero);
    }

    public Optional<Acomodacao> remover(int id) {

        Optional<Acomodacao> acomodacao = acomodacaoDao.recuperar(id);

        if (acomodacao.isPresent() &&
                !acomodacao.get().getHospedagens().isEmpty()) {
            throw new IllegalStateException(
                    "Não é possível remover uma acomodação que possui hospedagens."
            );
        }

        return acomodacaoDao.remover(id);
    }

    public List<Acomodacao> recuperarTodos() {
        return acomodacaoDao.recuperarTodos();
    }

    public boolean vazio() {
        return acomodacaoDao.vazio();
    }
}
