package com.yurif.projeto.service;

import com.yurif.projeto.dao.ProdutoDao;
import com.yurif.projeto.util.FabricaDeDaos;

public class ProdutoService {
    ProdutoDao produtoDao = FabricaDeDaos.getDao(ProdutoDao.class);
}
