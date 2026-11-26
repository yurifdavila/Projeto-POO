package com.yurif.projeto.model;

import com.yurif.projeto.annotation.Id;

import java.time.LocalDateTime;

public class Hospedagem {
    @Id
    private Integer id;
    private Cliente cliente;
    private Acomodacao acomodacao;
    private Fatura fatura;
    private LocalDateTime entradaPrevista;
    private LocalDateTime entradaReal;
    private LocalDateTime saidaPrevista;
    private LocalDateTime saidaReal;

    public Hospedagem(Cliente cliente, Acomodacao acomodacao, LocalDateTime entradaPrevista,Fatura fatura, LocalDateTime saidaPrevista) {
        this.cliente = cliente;
        this.acomodacao = acomodacao;
        this.entradaPrevista = entradaPrevista;
        this.saidaPrevista = saidaPrevista;
        this.fatura = fatura;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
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
