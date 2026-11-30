package com.yurif.projeto;

import com.yurif.projeto.model.Cliente;

import java.util.ArrayList;
import java.util.List;

public class Principal {
    public static void main(String[] args) {
        System.out.println("Inicializou o teste de modelos\n" +
                "vamos testar os modelos um por um");

        Cliente cliente1 = new Cliente(
                        "11111111102",
                        "Tester1",
                        "UFF",
                        "2198008-0808",
                        "tester1@gmail.com"
                ),
                cliente2 = new Cliente(
                        "11111111101",
                        "Tester2",
                        "UFF IC lab 306, Niterói",
                        "2198008-0804",
                        "tester2@id.uff.br"
                ),
                cliente3 = new Cliente(
                        "11111111100",
                        "Tester3",
                        "UFF IC 306, Niterói",
                        "2198008-0802",
                        "tester3@id.uff.br"
                );

        List<Cliente> listaClientes = new ArrayList<>();
        listaClientes.add(cliente1);
        listaClientes.add(cliente2);
        listaClientes.add(cliente3);

        //CONTINUAR TESTES DE MODELOS
        System.out.println("teste "+ cliente1.getNome());
    }
}
