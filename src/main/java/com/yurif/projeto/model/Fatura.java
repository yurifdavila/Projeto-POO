
package com.yurif.projeto.model;

import com.yurif.projeto.annotation.Id;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Fatura implements Serializable {

    @Id
    private int id;

    private BigDecimal valorPago;
    private LocalDateTime dataPagamento;
    private Hospedagem hospedagem;

    public Fatura(
            Hospedagem hospedagem,
            BigDecimal valorPago,
            LocalDateTime dataPagamento) {

        if (hospedagem == null) {
            throw new IllegalArgumentException(
                    "A hospedagem é obrigatória.");
        }

        if (valorPago == null
                || valorPago.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "O valor pago não pode ser nulo ou negativo.");
        }

        if (dataPagamento == null) {
            throw new IllegalArgumentException(
                    "A data do pagamento é obrigatória.");
        }

        this.hospedagem = hospedagem;
        this.valorPago = valorPago;
        this.dataPagamento = dataPagamento;
    }

    public int getId() {
        return id;
    }

    private void setId(int id) {
        this.id = id;
    }

    public BigDecimal getValorPago() {
        return valorPago;
    }

    public void setValorPago(BigDecimal valorPago) {
        if (valorPago == null
                || valorPago.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "O valor pago não pode ser nulo ou negativo.");
        }

        this.valorPago = valorPago;
    }

    public LocalDateTime getDataPagamento() {
        return dataPagamento;
    }

    public void setDataPagamento(LocalDateTime dataPagamento) {
        if (dataPagamento == null) {
            throw new IllegalArgumentException(
                    "A data do pagamento é obrigatória.");
        }

        this.dataPagamento = dataPagamento;
    }

    public Hospedagem getHospedagem() {
        return hospedagem;
    }

    public void setHospedagem(Hospedagem hospedagem) {
        if (hospedagem == null) {
            throw new IllegalArgumentException(
                    "A hospedagem é obrigatória.");
        }

        this.hospedagem = hospedagem;
    }
}
