package com.yurif.projeto.dao.Impl;

import com.yurif.projeto.dao.ClienteDao;
import com.yurif.projeto.model.Acomodacao;
import com.yurif.projeto.model.Cliente;

import java.util.List;
import java.util.Optional;

public class ClienteDaoImpl extends DaoGenericoImpl<Cliente> implements ClienteDao {
    @Override
    public Optional<Cliente> recuperarPorCpf(String cpf) {
        return map.values().stream()
                .filter(c -> c.getCpf() != null && c.getCpf().equals(cpf))
                .findFirst();
    }
}
