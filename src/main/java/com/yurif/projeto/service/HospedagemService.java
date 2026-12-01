
package com.yurif.projeto.service;

import com.yurif.projeto.dao.HospedagemDao;
import com.yurif.projeto.model.Acomodacao;
import com.yurif.projeto.model.Cliente;
import com.yurif.projeto.model.Hospedagem;
import com.yurif.projeto.util.FabricaDeDaos;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class HospedagemService {

    private final HospedagemDao hospedagemDao =
            FabricaDeDaos.getDao(HospedagemDao.class);

    private final ClienteService clienteService =
            new ClienteService();

    private final AcomodacaoService acomodacaoService =
            new AcomodacaoService();

    public Hospedagem reservarHospedagem(
            String cpf,
            String numeroAcomodacao,
            LocalDateTime entradaPrevista,
            LocalDateTime saidaPrevista) {

        if (cpf == null || cpf.isBlank()) {
            throw new IllegalArgumentException("CPF obrigatório.");
        }

        if (numeroAcomodacao == null || numeroAcomodacao.isBlank()) {
            throw new IllegalArgumentException("Número da acomodação obrigatório.");
        }

        if (entradaPrevista == null || saidaPrevista == null) {
            throw new IllegalArgumentException("As datas previstas são obrigatórias.");
        }

        if (!entradaPrevista.isBefore(saidaPrevista)) {
            throw new IllegalArgumentException(
                    "A entrada prevista deve ser anterior à saída prevista.");
        }

        Cliente cliente = clienteService.recuperar(cpf)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Cliente não encontrado."));

        Acomodacao acomodacao = acomodacaoService
                .recuperarPorNumero(numeroAcomodacao)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Acomodação não encontrada."));

        if (acomodacao.getPrecoDiaria() == null
                || acomodacao.getPrecoDiaria().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "A acomodação possui preço de diária inválido.");
        }

        if (!consultarDisponibilidade(
                acomodacao, entradaPrevista, saidaPrevista)) {
            throw new IllegalStateException(
                    "A acomodação já possui hospedagem nesse período.");
        }

        Hospedagem hospedagem = new Hospedagem(
                cliente,
                acomodacao,
                entradaPrevista,
                saidaPrevista
        );

        hospedagem.setPrecoDiaria(acomodacao.getPrecoDiaria());

        Hospedagem cadastrada = hospedagemDao.cadastrar(hospedagem);

        cliente.getHospedagens().add(cadastrada);
        acomodacao.getHospedagens().add(cadastrada);

        return cadastrada;
    }

    public boolean consultarDisponibilidade(
            Acomodacao acomodacao,
            LocalDateTime entrada,
            LocalDateTime saida) {

        if (acomodacao == null || entrada == null || saida == null) {
            throw new IllegalArgumentException(
                    "Acomodação e datas são obrigatórias.");
        }

        if (!entrada.isBefore(saida)) {
            throw new IllegalArgumentException(
                    "O período informado é inválido.");
        }

        List<Hospedagem> hospedagens =
                hospedagemDao.recuperarPorAcomodacaoId(
                        acomodacao.getId());

        return hospedagens.stream().noneMatch(h -> {

            LocalDateTime fimExistente =
                    h.getSaidaReal() != null
                            ? h.getSaidaReal()
                            : LocalDateTime.MAX;

            return entrada.isBefore(fimExistente)
                    && h.getEntradaPrevista().isBefore(saida);
        });
    }

    public Optional<Hospedagem> recuperar(int id) {
        return hospedagemDao.recuperar(id);
    }

    public List<Hospedagem> recuperarPorCliente(String cpf) {
        if (cpf == null || cpf.isBlank()) {
            throw new IllegalArgumentException("CPF obrigatório.");
        }

        return hospedagemDao.recuperarPorClienteCpf(cpf.trim());
    }

    public List<Hospedagem> recuperarPorAcomodacao(int acomodacaoId) {
        return hospedagemDao.recuperarPorAcomodacaoId(acomodacaoId);
    }

    public List<Hospedagem> recuperarAbertas() {
        return hospedagemDao.recuperarAbertas();
    }

    public List<Hospedagem> recuperarAbertasPorCliente(String cpf) {
        if (cpf == null || cpf.isBlank()) {
            throw new IllegalArgumentException("CPF obrigatório.");
        }

        return recuperarPorCliente(cpf).stream()
                .filter(h -> h.getSaidaReal() == null)
                .toList();
    }

    public List<Hospedagem> recuperarTodos() {
        return hospedagemDao.recuperarTodos();
    }

    public Hospedagem registrarEntrada(int hospedagemId) {

        Hospedagem hospedagem = hospedagemDao.recuperar(hospedagemId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Hospedagem não encontrada."));

        if (hospedagem.getEntradaReal() != null) {
            throw new IllegalStateException(
                    "O check-in já foi registrado.");
        }

        if (hospedagem.getSaidaReal() != null) {
            throw new IllegalStateException(
                    "A hospedagem já foi encerrada.");
        }

        hospedagem.setEntradaReal(LocalDateTime.now());

        return hospedagem;
    }

    public Hospedagem registrarSaida(int hospedagemId) {

        Hospedagem hospedagem = hospedagemDao.recuperar(hospedagemId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Hospedagem não encontrada."));

        if (hospedagem.getEntradaReal() == null) {
            throw new IllegalStateException(
                    "Não é possível registrar saída sem entrada real.");
        }

        if (hospedagem.getSaidaReal() != null) {
            throw new IllegalStateException(
                    "A saída já foi registrada.");
        }

        LocalDateTime saida = LocalDateTime.now();

        if (saida.isBefore(hospedagem.getEntradaReal())) {
            throw new IllegalStateException(
                    "A saída não pode ser anterior à entrada.");
        }

        hospedagem.setSaidaReal(saida);

        return hospedagem;
    }
}
