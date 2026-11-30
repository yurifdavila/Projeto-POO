package com.yurif.projeto.model;

import com.yurif.projeto.annotation.Id;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Fatura {

    @Id
    private int id;
    private BigDecimal valorPago = BigDecimal.ZERO;
    private LocalDateTime horapgt;
    private Hospedagem hospedagem;

    public Fatura(BigDecimal valorPago, LocalDateTime horapgt, Hospedagem hospedagem) {
        this.valorPago = valorPago;
        this.horapgt = horapgt;
        this.hospedagem = hospedagem;
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Hospedagem getHospedagem() {
        return hospedagem;
    }

    public void setHospedagem(Hospedagem hospedagem) {
        this.hospedagem = hospedagem;
    }

    public BigDecimal getValorPago() {
        return valorPago;
    }

    public void setValorPago(BigDecimal valorPago) {
        this.valorPago = valorPago;
    }

    public LocalDateTime getHorapgt() {
        return horapgt;
    }

    public void setHorapgt(LocalDateTime horapgt) {
        this.horapgt = horapgt;
    }
}
