package com.yurif.projeto.model;

import com.yurif.projeto.annotation.Id;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Hospedagem {
    @Id
    private int id;
    private Cliente cliente;
    private Acomodacao acomodacao;
    private Fatura fatura;
    private BigDecimal precoDiaria;
    private LocalDateTime entradaPrevista;
    private LocalDateTime entradaReal;
    private LocalDateTime saidaPrevista;
    private LocalDateTime saidaReal;
    private List<Consumo> consumos = new ArrayList<>();

    public Hospedagem(Cliente cliente, Acomodacao acomodacao, LocalDateTime entradaPrevista, LocalDateTime saidaPrevista) {
        this.cliente = cliente;
        this.acomodacao = acomodacao;
        this.entradaPrevista = entradaPrevista;
        this.saidaPrevista = saidaPrevista;
        if (acomodacao != null) {
            this.precoDiaria = acomodacao.getPrecoDiaria();
        }
    }

    public Hospedagem(Cliente cliente, Acomodacao acomodacao, LocalDateTime entradaPrevista, Fatura fatura, LocalDateTime saidaPrevista) {
        this(cliente, acomodacao, entradaPrevista, saidaPrevista);
        this.fatura = fatura;
        this.precoDiaria = acomodacao.getPrecoDiaria();
    }

    public List<Consumo> getConsumos() {
        return consumos;
    }

    public Fatura getFatura() {
        return fatura;
    }
    public void setFatura(Fatura fatura) {
        this.fatura = fatura;
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Acomodacao getAcomodacao() {
        return acomodacao;
    }

    public void setAcomodacao(Acomodacao acomodacao) {
        this.acomodacao = acomodacao;
    }

    public Fatura getFatura() {
        return fatura;
    }

    public void setFatura(Fatura fatura) {
        this.fatura = fatura;
    }

    public BigDecimal getPrecoDiaria() {
        return precoDiaria;
    }

    public void setPrecoDiaria(BigDecimal precoDiaria) {
        this.precoDiaria = precoDiaria;
    }

    public LocalDateTime getEntradaPrevista() {
        return entradaPrevista;
    }

    public void setEntradaPrevista(LocalDateTime entradaPrevista) {
        this.entradaPrevista = entradaPrevista;
    }

    public LocalDateTime getEntradaReal() {
        return entradaReal;
    }

    public void setEntradaReal(LocalDateTime entradaReal) {
        this.entradaReal = entradaReal;
    }

    public LocalDateTime getSaidaPrevista() {
        return saidaPrevista;
    }

    public void setSaidaPrevista(LocalDateTime saidaPrevista) {
        this.saidaPrevista = saidaPrevista;
    }

    public LocalDateTime getSaidaReal() {
        return saidaReal;
    }

    public void setSaidaReal(LocalDateTime saidaReal) {
        this.saidaReal = saidaReal;
    }
}