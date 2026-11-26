package com.yurif.projeto.service;

import com.yurif.projeto.dao.ClienteDao;
import com.yurif.projeto.util.FabricaDeDaos;

public class ClienteService {
    ClienteDao clienteDao = FabricaDeDaos.getDao(ClienteDao.class);

}
