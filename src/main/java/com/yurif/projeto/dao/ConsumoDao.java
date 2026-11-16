package com.yurif.projeto.dao;

import java.util.List;
import com.yurif.projeto.model.Produto;

public interface ConsumoDao {
    double calculoConsumo(double total, List<Produto> produtos);
}
