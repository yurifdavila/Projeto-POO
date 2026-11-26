package com.yurif.projeto.model;

import com.yurif.projeto.annotation.Id;

import java.math.BigDecimal;

public class Acomodacao {
    @Id
    private Integer id;
    private String numero;
    private BigDecimal precoDiaria;
    private Hospedagem hospedagem;

    public Acomodacao(Integer id, String numero, BigDecimal precoDiaria, Hospedagem hospedagem) {
        this.id = id;
        this.numero = numero;
        this.precoDiaria = precoDiaria;
        this.hospedagem = hospedagem;
    }

    public Hospedagem getHospedagem() {
        return hospedagem;
    }

    public void setHospedagem(Hospedagem hospedagem) {
        this.hospedagem = hospedagem;
    }


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public BigDecimal getPrecoDiaria() {
        return precoDiaria;
    }

    public void setPrecoDiaria(BigDecimal precoDiaria) {
        this.precoDiaria = precoDiaria;
    }
}
