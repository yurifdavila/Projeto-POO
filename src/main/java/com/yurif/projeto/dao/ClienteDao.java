package com.yurif.projeto.dao;

import com.yurif.projeto.model.Acomodacao;
import com.yurif.projeto.model.Cliente;

import java.util.List;

public interface ClienteDao {
    List<Cliente> recuperarTodosClientes();
    Acomodacao recuperarAcomodacao(Cliente cliente);
    double calculoDeConta(double valorHospedagem, double consumoTotal);


}
