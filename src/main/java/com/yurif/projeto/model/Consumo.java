
package com.yurif.projeto.model;

import com.yurif.projeto.annotation.Id;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Consumo {

    @Id
    private int id;

    private int quantidade = 1;
    private BigDecimal preco;
    private Hospedagem hospedagem;
    private Produto produto;
    private LocalDateTime dataHora;

    public Consumo(Hospedagem hospedagem, Produto produto) {
        this(hospedagem, produto, 1);
    }

    public Consumo(Hospedagem hospedagem, Produto produto, int quantidade) {
        if (hospedagem == null) {
            throw new IllegalArgumentException("Hospedagem obrigatória.");
        }

        if (produto == null) {
            throw new IllegalArgumentException("Produto obrigatório.");
        }

        if (produto.getPreco() == null
                || produto.getPreco().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Preço do produto inválido.");
        }

        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }

        this.hospedagem = hospedagem;
        this.produto = produto;
        this.quantidade = quantidade;

        // Guarda o preço vigente no momento do consumo.
        this.preco = produto.getPreco();

        this.dataHora = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }
        this.quantidade = quantidade;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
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
