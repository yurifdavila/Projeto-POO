package com.yurif.projeto.model;

import java.util.List; //Yuri change
import com.yurif.projeto.annotation.Id;

import java.time.LocalDateTime;

public class Consumo {
    @Id
    private Integer id;

    private Hospedagem hospedagem;
    private Produto produto;
    private LocalDateTime dataHora;

    public Consumo(Hospedagem hospedagem, Produto produto, LocalDateTime dataHora) {
        this.hospedagem = hospedagem;
        this.produto = produto;
        this.dataHora = dataHora;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Hospedagem getHospedagem() {
        return hospedagem;
    }

    public void setHospedagem(Hospedagem hospedagem) {
        this.hospedagem = hospedagem;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }
}
