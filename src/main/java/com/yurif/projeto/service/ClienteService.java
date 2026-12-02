package com.yurif.projeto.service;

import com.yurif.projeto.dao.ClienteDao;
import com.yurif.projeto.exception.CpfJaCadastradoException;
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
        validarCpf(cpf);
        return clienteDao.recuperarPorCpf(cpf.trim());
    }

    public Cliente cadastrar(Cliente cliente) {

        if (cliente == null) {
            throw new IllegalArgumentException("Cliente nao pode ser nulo.");
        }

        validarCpf(cliente.getCpf());

        if (cliente.getNome() == null || cliente.getNome().isBlank()) {
            throw new IllegalArgumentException("Nome obrigatorio.");
        }

        validarTelefone(cliente.getTelefone());

        cliente.setCpf(cliente.getCpf().trim());
        cliente.setTelefone(cliente.getTelefone().trim());

        if (recuperar(cliente.getCpf()).isPresent()) {
            throw new CpfJaCadastradoException(
                    "Ja existe um cliente cadastrado com o CPF: "
                            + cliente.getCpf()
            );
        }

        return clienteDao.cadastrar(cliente);
    }

    private void validarCpf(String cpf) {
        if (cpf == null || !cpf.trim().matches("\\d{11}")) {
            throw new IllegalArgumentException(
                    "CPF invalido. Informe apenas numeros com exatamente 11 digitos."
            );
        }
    }

    private void validarTelefone(String telefone) {
        if (telefone == null || !telefone.trim().matches("\\d{10,11}")) {
            throw new IllegalArgumentException(
                    "Telefone invalido. Informe apenas numeros com 10 ou 11 digitos."
            );
        }
    }

    public Cliente remover(String cpf) {
        Cliente cliente = recuperar(cpf)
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