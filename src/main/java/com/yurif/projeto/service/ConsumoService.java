package com.yurif.projeto.service;

import com.yurif.projeto.dao.ConsumoDao;
import com.yurif.projeto.exception.EntidadeNaoEncontradaException;
import com.yurif.projeto.model.Cliente;
import com.yurif.projeto.model.Consumo;
import com.yurif.projeto.util.FabricaDeDaos;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class ConsumoService {
    ConsumoDao consumoDao = FabricaDeDaos.getDao(ConsumoDao.class);
    public Consumo cadastrar(Consumo consumo){
        return consumoDao.cadastrar(consumo);
    }
    public Optional<Consumo> recuperar(int id){
        return consumoDao.recuperar(id);
    }
    public BigDecimal calcula_consumo(List<Consumo>itensConsumidos){
        BigDecimal total = BigDecimal.ZERO;
        for (Consumo itenConsumido:itensConsumidos){
            BigDecimal subtotal = itenConsumido.getPreco().multiply(BigDecimal.valueOf(itenConsumido.getQuantidade()));
            total = total.add(subtotal);
        }
        return total;
    }
    public Consumo remover(int id) {
        Consumo consumo = consumoDao.recuperar(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException(
                        "Consumo com id = " + id + " não encontrado."));

        if (consumo.getHospedagem().getFatura() != null) {
            throw new RuntimeException(
                    "Não é possível remover um consumo de uma hospedagem já faturada.");
        }
        consumo.getHospedagem().getConsumos().remove(consumo);
        return consumoDao.remover(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException(
                        "Consumo com id = " + id + " não encontrado."));
    }
    public List<Consumo> recuperarTodos() {
        return consumoDao.recuperarTodos();
    }
    public boolean vazio() {
        return consumoDao.vazio();
    }
}
