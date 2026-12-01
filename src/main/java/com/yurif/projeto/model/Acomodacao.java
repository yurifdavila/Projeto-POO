
package com.yurif.projeto.model;

import com.yurif.projeto.annotation.Id;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Acomodacao implements Serializable {

    @Id
    private int id;

    private String numero;
    private BigDecimal precoDiaria;
    private List<Hospedagem> hospedagens = new ArrayList<>();

    public Acomodacao(String numero, BigDecimal precoDiaria) {
        this.numero = numero;
        this.precoDiaria = precoDiaria;
    }

    public int getId() {
        return id;
    }

    private void setId(int id) {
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

    public List<Hospedagem> getHospedagens() {
        return hospedagens;
    }

    public void setHospedagem(List<Hospedagem> hospedagens) {
        this.hospedagens = hospedagens;
    }
}
