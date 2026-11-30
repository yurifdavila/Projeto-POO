package com.yurif.projeto.service;

import com.yurif.projeto.dao.ConsumoDao;
import com.yurif.projeto.model.Consumo;
import com.yurif.projeto.model.Produto;
import com.yurif.projeto.util.FabricaDeDaos;

import java.math.BigDecimal;
import java.util.List;

public class ConsumoService {
    ConsumoDao consumoDao = FabricaDeDaos.getDao(ConsumoDao.class);
    public BigDecimal calcula_consumo(List<Consumo>itensConsumidos){
        BigDecimal total = BigDecimal.ZERO;
        for (Consumo itenConsumido:itensConsumidos){
            total = total.add(itenConsumido.getPreco());
        }
        return total;
    }
}
