package com.yurif.projeto.dao;

import com.yurif.projeto.model.Acomodacao;
import com.yurif.projeto.model.Cliente;

import java.util.List;
import java.util.Optional;

public interface ClienteDao extends DaoGenerico<Cliente> {
    Optional<Cliente> recuperarPorCpf(String cpf);

}
