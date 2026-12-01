package com.yurif.projeto;

import com.yurif.projeto.model.Acomodacao;
import com.yurif.projeto.model.Cliente;
import com.yurif.projeto.model.Produto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Principal {
    public static void main(String[] args) {
        testarCliente();
        testarProduto();
        testarAcomodacao();
    }

    public static void testarCliente() {
        System.out.println("\nInicializou o teste de Cliente\n");

        List<Cliente> listaClientes = new ArrayList<>();

        listaClientes.add(new Cliente(
                "11111111102",
                        "Tester1",
                "UFF",
                "2198008-0808",
                "tester1@gmail.com"
        ));
        listaClientes.add(new Cliente(
                "11111111101",
                        "Tester2",
                "UFF IC lab 306, Niterói",
                "2198008-0804",
                "tester2@id.uff.br"
        ));
        listaClientes.add(new Cliente(
                        "11111111100",
                "Tester3",
                "UFF IC 306, Niterói",
                "2198008-0802",
                "tester3@id.uff.br"
        ));

        for (Cliente cliente : listaClientes) {
            System.out.println("Cliente " + cliente.getId() + " : " + cliente.getNome() + " " + cliente.getEmail() + " " + cliente.getTelefone() + " " + cliente.getEndereco());

            cliente.setNome(cliente.getNome() + "Mod");
            cliente.setEmail(cliente.getEmail() + "Mod");
            cliente.setTelefone(cliente.getTelefone() + "Mod");
            cliente.setEndereco(cliente.getEndereco() + "Mod");

            System.out.println("ClienteMod " + cliente.getId() + " : " + cliente.getNome() + " " + cliente.getEmail() + " " + cliente.getTelefone() + " " + cliente.getEndereco());
        }
    }
    public static void testarProduto() {
        System.out.println("\nInicializou o teste de Produto\n");

        List<Produto> listaProduto = new ArrayList<>();

        listaProduto.add(new Produto("Coca-Cola 395ml",7.50));
        listaProduto.add(new Produto("Coca-Cola 600ml",10.0));
        listaProduto.add(new Produto("Coca-Cola 2L",16.50));
        listaProduto.add(new Produto("Café 200ml",3.50));
        listaProduto.add(new Produto("Pão com ovo",3.50));
        listaProduto.add(new Produto("KitKat chocolate branco", 3.0));

        for (Produto produto : listaProduto) {
            System.out.println("Produto " + produto.getId() + " : " + produto.getNome() + " " + produto.getPreco());

            produto.setNome(produto.getNome() + " PREMIUM");
            produto.setPreco(Math.round(produto.getPreco() * 11.5 ) / 10.0);

            System.out.println("Produto " + produto.getId() + " : " + produto.getNome() + " " + produto.getPreco());
        }
    }
    public static void testarAcomodacao() {
        System.out.println("\nInicializou o teste de Acomodação\n");

        List<Acomodacao> listaAcomodacao = new ArrayList<>();

        listaAcomodacao.add(new Acomodacao("S-192", 425.0));
        listaAcomodacao.add(new Acomodacao("S-196", 400.0));
        listaAcomodacao.add(new Acomodacao("C-113", 180.0));
        listaAcomodacao.add(new Acomodacao("V-174", 310.0));
        listaAcomodacao.add(new Acomodacao("P-171", 265.0));

        for (Acomodacao acomodacao : listaAcomodacao) {
            System.out.println("Acomodação " + acomodacao.getId() + " : " + acomodacao.getNumero() + " R$" + acomodacao.getPrecoDiaria());
        }
    }
}
