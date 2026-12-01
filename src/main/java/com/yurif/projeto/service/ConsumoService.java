
package com.yurif.projeto.service;

import com.yurif.projeto.dao.ConsumoDao;
import com.yurif.projeto.exception.EntidadeNaoEncontradaException;
import com.yurif.projeto.model.Consumo;
import com.yurif.projeto.model.Hospedagem;
import com.yurif.projeto.model.Produto;
import com.yurif.projeto.util.FabricaDeDaos;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class ConsumoService {

    private final ConsumoDao consumoDao =
            FabricaDeDaos.getDao(ConsumoDao.class);

    private final HospedagemService hospedagemService =
            new HospedagemService();

    private final ProdutoService produtoService =
            new ProdutoService();

    public Consumo registrarConsumo(
            int hospedagemId,
            int produtoId,
            int quantidade) {

        if (quantidade <= 0) {
            throw new IllegalArgumentException(
                    "A quantidade deve ser maior que zero.");
        }

        Hospedagem hospedagem = hospedagemService.recuperar(hospedagemId)
                .orElseThrow(() -> new EntidadeNaoEncontradaException(
                        "Hospedagem não encontrada."));

        if (hospedagem.getSaidaReal() != null
                || hospedagem.getFatura() != null) {
            throw new IllegalStateException(
                    "Não é possível registrar consumo em uma hospedagem encerrada.");
        }

        if (hospedagem.getEntradaReal() == null) {
            throw new IllegalStateException(
                    "Não é possível registrar consumo antes do check-in.");
        }

        Produto produto = produtoService.recuperar(produtoId)
                .orElseThrow(() -> new EntidadeNaoEncontradaException(
                        "Produto não encontrado."));

        Consumo consumo = new Consumo(
                hospedagem,
                produto,
                quantidade
        );

        Consumo cadastrado = consumoDao.cadastrar(consumo);

        hospedagem.getConsumos().add(cadastrado);

        return cadastrado;
    }

    public Consumo cadastrar(Consumo consumo) {

        if (consumo == null) {
            throw new IllegalArgumentException("Consumo não pode ser nulo.");
        }

        if (consumo.getHospedagem() == null
                || consumo.getProduto() == null) {
            throw new IllegalArgumentException(
                    "Consumo deve possuir hospedagem e produto.");
        }

        if (consumo.getQuantidade() <= 0) {
            throw new IllegalArgumentException(
                    "A quantidade deve ser maior que zero.");
        }

        Hospedagem hospedagem = consumo.getHospedagem();

        if (hospedagem.getSaidaReal() != null
                || hospedagem.getFatura() != null) {
            throw new IllegalStateException(
                    "Não é possível registrar consumo em uma hospedagem encerrada.");
        }

        if (hospedagem.getEntradaReal() == null) {
            throw new IllegalStateException(
                    "Não é possível registrar consumo antes do check-in.");
        }

        Consumo cadastrado = consumoDao.cadastrar(consumo);
        hospedagem.getConsumos().add(cadastrado);

        return cadastrado;
    }

    public Optional<Consumo> recuperar(int id) {
        return consumoDao.recuperar(id);
    }

    public List<Consumo> recuperarPorHospedagem(int hospedagemId) {
        return consumoDao.recuperarPorHospedagemId(hospedagemId);
    }

    public BigDecimal calcula_consumo(List<Consumo> itensConsumidos) {

        BigDecimal total = BigDecimal.ZERO;

        if (itensConsumidos == null) {
            return total;
        }

        for (Consumo item : itensConsumidos) {
            BigDecimal subtotal = item.getPreco().multiply(
                    BigDecimal.valueOf(item.getQuantidade())
            );

            total = total.add(subtotal);
        }

        return total;
    }

    public Consumo remover(int id) {

        Consumo consumo = consumoDao.recuperar(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException(
                        "Consumo com id = " + id + " não encontrado."));

        if (consumo.getHospedagem().getFatura() != null) {
            throw new IllegalStateException(
                    "Não é possível remover um consumo de uma hospedagem já faturada.");
        }

        consumo.getHospedagem().getConsumos().remove(consumo);

        return consumoDao.remover(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException(
                        "Consumo com id = " + id + " não encontrado."));
    }

    public List<Consumo> recuperarTodos() {
        return consumoDao.recuperarTodos();
    }

    public boolean vazio() {
        return consumoDao.vazio();
    }
}
