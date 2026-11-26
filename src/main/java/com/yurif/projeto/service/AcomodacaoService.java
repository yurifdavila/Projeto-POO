package com.yurif.projeto.service;

import com.yurif.projeto.dao.AcomodacaoDao;
import com.yurif.projeto.util.FabricaDeDaos;

public class AcomodacaoService {
    AcomodacaoDao acomodacaoDao = FabricaDeDaos.getDao(AcomodacaoDao.class);


}
