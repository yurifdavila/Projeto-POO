package com.yurif.projeto.model;

import com.yurif.projeto.annotation.Id;

public class Acomodacao {
    @Id
    private Integer id;

    private String numero;
    private Double precoDiaria;

    public Acomodacao(String numero, Double precoDiaria) {
        this.numero = numero;
        this.precoDiaria = precoDiaria;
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

    public Double getPrecoDiaria() {
        return precoDiaria;
    }

    public void setPrecoDiaria(Double precoDiaria) {
        this.precoDiaria = precoDiaria;
    }
}
