
package com.yurif.projeto.service;

import com.yurif.projeto.dao.FaturaDao;
import com.yurif.projeto.exception.EntidadeNaoEncontradaException;
import com.yurif.projeto.model.Fatura;
import com.yurif.projeto.model.Hospedagem;
import com.yurif.projeto.model.Consumo;
import com.yurif.projeto.util.FabricaDeDaos;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

public class FaturaService {

    private final FaturaDao faturaDao =
            FabricaDeDaos.getDao(FaturaDao.class);

    private final HospedagemService hospedagemService =
            new HospedagemService();

    private final ConsumoService consumoService =
            new ConsumoService();

    public Fatura fecharConta(int hospedagemId) {

        Hospedagem hospedagem = hospedagemService.recuperar(hospedagemId)
                .orElseThrow(() -> new EntidadeNaoEncontradaException(
                        "Hospedagem com ID = " + hospedagemId
                                + " não encontrada."));

        if (hospedagem.getFatura() != null
                || faturaDao.recuperarPorHospedagemId(hospedagemId)
                .isPresent()) {

            throw new IllegalStateException(
                    "Essa hospedagem já possui uma fatura.");
        }

        if (hospedagem.getEntradaReal() == null) {
            throw new IllegalStateException(
                    "Não é possível fechar uma hospedagem "
                            + "sem registrar a entrada real.");
        }

        LocalDateTime dataPagamento = LocalDateTime.now();

        LocalDateTime saidaReal = hospedagem.getSaidaReal();

        if (saidaReal == null) {
            saidaReal = dataPagamento;
        }

        if (saidaReal.isBefore(hospedagem.getEntradaReal())) {
            throw new IllegalStateException(
                    "A saída real não pode ser anterior à entrada real.");
        }

        BigDecimal valorTotal = calcularValorTotal(hospedagem);

        Fatura fatura = new Fatura(
                hospedagem,
                valorTotal,
                dataPagamento
        );

        Fatura faturaCadastrada = faturaDao.cadastrar(fatura);

        hospedagem.setSaidaReal(saidaReal);
        hospedagem.setFatura(faturaCadastrada);

        return faturaCadastrada;
    }

    public BigDecimal calcularValorHospedagem(Hospedagem hospedagem) {

        if (hospedagem == null) {
            throw new IllegalArgumentException(
                    "Hospedagem não pode ser nula.");
        }

        if (hospedagem.getEntradaPrevista() == null
                || hospedagem.getSaidaPrevista() == null) {

            throw new IllegalArgumentException(
                    "As datas previstas da hospedagem são obrigatórias.");
        }

        if (!hospedagem.getEntradaPrevista()
                .isBefore(hospedagem.getSaidaPrevista())) {

            throw new IllegalArgumentException(
                    "O período previsto da hospedagem é inválido.");
        }

        if (hospedagem.getPrecoDiaria() == null
                || hospedagem.getPrecoDiaria()
                .compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException(
                    "O preço histórico da diária é inválido.");
        }

        long diarias = ChronoUnit.DAYS.between(
                hospedagem.getEntradaPrevista().toLocalDate(),
                hospedagem.getSaidaPrevista().toLocalDate()
        );

        diarias = Math.max(1, diarias);

        return hospedagem.getPrecoDiaria().multiply(
                BigDecimal.valueOf(diarias)
        );
    }

    public BigDecimal calcularValorConsumos(Hospedagem hospedagem) {

        if (hospedagem == null) {
            throw new IllegalArgumentException(
                    "Hospedagem não pode ser nula.");
        }

        List<Consumo> consumos =
                consumoService.recuperarPorHospedagem(hospedagem.getId());

        return consumoService.calcula_consumo(consumos);
    }

    public BigDecimal calcularValorTotal(Hospedagem hospedagem) {

        BigDecimal valorHospedagem =
                calcularValorHospedagem(hospedagem);

        BigDecimal valorConsumos =
                calcularValorConsumos(hospedagem);

        return valorHospedagem.add(valorConsumos);
    }

    public Optional<Fatura> recuperar(int id) {
        return faturaDao.recuperar(id);
    }

    public Optional<Fatura> recuperarPorHospedagem(int hospedagemId) {
        return faturaDao.recuperarPorHospedagemId(hospedagemId);
    }

    public List<Fatura> recuperarTodos() {
        return faturaDao.recuperarTodos();
    }

    public boolean vazio() {
        return faturaDao.vazio();
    }
}
