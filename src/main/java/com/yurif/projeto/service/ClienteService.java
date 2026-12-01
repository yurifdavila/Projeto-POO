
package com.yurif.projeto.service;

import com.yurif.projeto.dao.ClienteDao;
import com.yurif.projeto.exception.EntidadeComHospedagensException;
import com.yurif.projeto.exception.EntidadeNaoEncontradaException;
import com.yurif.projeto.model.Cliente;
import com.yurif.projeto.util.FabricaDeDaos;

import java.util.List;
import java.util.Optional;

public class ClienteService {

    private final ClienteDao clienteDao =
            FabricaDeDaos.getDao(ClienteDao.class);

    public Optional<Cliente> recuperar(String cpf) {
        if (cpf == null || cpf.isBlank()) {
            throw new IllegalArgumentException("CPF obrigatório.");
        }

        return clienteDao.recuperarPorCpf(cpf.trim());
    }

    public Cliente cadastrar(Cliente cliente) {

        if (cliente == null) {
            throw new IllegalArgumentException("Cliente não pode ser nulo.");
        }

        if (cliente.getCpf() == null || cliente.getCpf().isBlank()) {
            throw new IllegalArgumentException("CPF obrigatório.");
        }

        if (cliente.getNome() == null || cliente.getNome().isBlank()) {
            throw new IllegalArgumentException("Nome obrigatório.");
        }

        cliente.setCpf(cliente.getCpf().trim());

        if (clienteDao.recuperarPorCpf(cliente.getCpf()).isPresent()) {
            throw new IllegalArgumentException(
                    "Já existe um cliente cadastrado com o CPF: "
                            + cliente.getCpf()
            );
        }

        return clienteDao.cadastrar(cliente);
    }

    public Cliente remover(String cpf) {

        if (cpf == null || cpf.isBlank()) {
            throw new IllegalArgumentException("CPF obrigatório.");
        }

        Cliente cliente = clienteDao.recuperarPorCpf(cpf.trim())
                .orElseThrow(() -> new EntidadeNaoEncontradaException(
                        "Cliente com CPF = " + cpf + " não encontrado."
                ));

        if (!cliente.getHospedagens().isEmpty()) {
            throw new EntidadeComHospedagensException(
                    "O cliente com CPF = " + cpf
                            + " não pode ser removido pois possui hospedagens."
            );
        }

        return clienteDao.remover(cliente.getId())
                .orElseThrow(() -> new EntidadeNaoEncontradaException(
                        "Cliente com CPF = " + cpf + " não encontrado."
                ));
    }

    public List<Cliente> recuperarTodos() {
        return clienteDao.recuperarTodos();
    }

    public boolean vazio() {
        return clienteDao.vazio();
    }
}
