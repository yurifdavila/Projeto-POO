package com.yurif.projeto.service;

import com.yurif.projeto.dao.HospedagemDao;
import com.yurif.projeto.util.FabricaDeDaos;

public class HospedagemService {
    HospedagemDao hospedagemDao = FabricaDeDaos.getDao(HospedagemDao.class);
}
