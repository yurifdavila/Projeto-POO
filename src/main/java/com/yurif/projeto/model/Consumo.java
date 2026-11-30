package com.yurif.projeto.model;

import com.yurif.projeto.annotation.Id;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Consumo {
    @Id
    private int id;
    private BigDecimal preco;
    private int quantidade = 1;
    private Hospedagem hospedagem;
    private Produto produto;
    private LocalDateTime dataHora;

    public Consumo(Hospedagem hospedagem, Produto produto, LocalDateTime dataHora) {
        this(hospedagem, produto, 1, dataHora);
    }

    public Consumo(Hospedagem hospedagem, Produto produto, int quantidade, LocalDateTime dataHora) {
        this.hospedagem = hospedagem;
        this.produto = produto;
        this.quantidade = quantidade > 0 ? quantidade : 1;
        this.dataHora = dataHora != null ? dataHora : LocalDateTime.now();
        if (produto != null) {
            this.preco = produto.getPreco();
        }
    }

    public BigDecimal getValorTotal() {
        if (preco == null) {
            return BigDecimal.ZERO;
        }
        return preco.multiply(BigDecimal.valueOf(quantidade));
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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