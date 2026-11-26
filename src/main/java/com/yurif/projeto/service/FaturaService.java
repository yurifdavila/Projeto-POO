package com.yurif.projeto.service;

import com.yurif.projeto.dao.FaturaDao;
import com.yurif.projeto.util.FabricaDeDaos;

public class FaturaService {
    FaturaDao faturaDao = FabricaDeDaos.getDao(FaturaDao.class);
}
