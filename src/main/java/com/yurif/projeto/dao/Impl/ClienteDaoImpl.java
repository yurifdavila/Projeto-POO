package com.yurif.projeto.dao.Impl;

import com.yurif.projeto.dao.ClienteDao;
import com.yurif.projeto.model.Acomodacao;
import com.yurif.projeto.model.Cliente;

import java.util.List;

public class ClienteDaoImpl implements ClienteDao {

    @Override
    public List<Cliente> recuperarTodosClientes() {
        return null;
    }

    @Override
    public Acomodacao recuperarAcomodacao(Cliente cliente) {
        return null;
    }

    @Override
    public double calculoDeConta(double valorHospedagem, double consumoTotal) {
        double conta;
        conta = valorHospedagem + consumoTotal;
        return conta;
    }
}
