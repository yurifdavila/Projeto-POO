package com.yurif.projeto.service;

import com.yurif.projeto.dao.ConsumoDao;
import com.yurif.projeto.model.Produto;
import com.yurif.projeto.util.FabricaDeDaos;

import java.math.BigDecimal;
import java.util.List;

public class ConsumoService {
    ConsumoDao consumoDao = FabricaDeDaos.getDao(ConsumoDao.class);
    public BigDecimal calcula_consumo(List<Produto>produtos){
        BigDecimal total = BigDecimal.ZERO;
        for (Produto produto:produtos){
            total.add(produto.getPreco());
        }
        return total;
    }
}
