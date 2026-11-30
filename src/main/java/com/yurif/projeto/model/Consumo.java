package com.yurif.projeto.model;

import com.yurif.projeto.annotation.Id;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Consumo {
    @Id
    private int id;


    private int quantidade = 1;
    private BigDecimal preco;
    private int quantidade = 1;
    private Hospedagem hospedagem;
    private Produto produto;
    private LocalDateTime dataHora;

    public Consumo(Hospedagem hospedagem, Produto produto, int quantidade) {
        this.hospedagem = hospedagem;
        this.produto = produto;
        this.quantidade = quantidade;
        this.preco = produto.getPreco();
        this.dataHora = LocalDateTime.now();
    }
    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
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