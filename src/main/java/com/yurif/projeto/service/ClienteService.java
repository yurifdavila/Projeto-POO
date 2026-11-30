package com.yurif.projeto.service;

import com.yurif.projeto.dao.ClienteDao;
import com.yurif.projeto.exception.EntidadeComHospedagensException;
import com.yurif.projeto.exception.EntidadeNaoEncontradaException;
import com.yurif.projeto.model.Cliente;
import com.yurif.projeto.util.FabricaDeDaos;

import java.util.List;
import java.util.Optional;

public class ClienteService {
    ClienteDao clienteDao = FabricaDeDaos.getDao(ClienteDao.class);
    public Optional<Cliente> recuperar(String cpf){
        return clienteDao.recuperarPorCpf(cpf);
    }
    public Cliente cadastrar(Cliente cliente) {
        if (clienteDao.recuperarPorCpf(cliente.getCpf()).isPresent()) {
            throw new RuntimeException("Já existe um cliente cadastrado com o CPF: " + cliente.getCpf());
        }
        return clienteDao.cadastrar(cliente);
    }
    public Cliente remover(String cpf) {
        Cliente cliente = clienteDao.recuperarPorCpf(cpf)
                .orElseThrow(() -> new EntidadeNaoEncontradaException(
                        "Cliente com CPF = " + cpf + " não encontrado."));

        if (cliente.getHospedagens().isEmpty()) {
            return clienteDao.remover(cliente.getId())
                    .orElseThrow(() -> new EntidadeNaoEncontradaException(
                            "Cliente com CPF = " + cpf + " não encontrado."));
        } else {
            throw new EntidadeComHospedagensException(
                    "O cliente com CPF = " + cpf +
                            " não pode ser removido pois possui hospedagens.");
        }
    }
    public List<Cliente> recuperarTodos() {
        return clienteDao.recuperarTodos();
    }
    public boolean vazio() {
        return clienteDao.vazio();
    }
}
