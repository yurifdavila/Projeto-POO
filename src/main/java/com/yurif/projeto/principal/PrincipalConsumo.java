
package com.yurif.projeto.principal;

import com.yurif.projeto.Principal;
import com.yurif.projeto.model.Consumo;
import com.yurif.projeto.model.Hospedagem;
import com.yurif.projeto.model.Produto;
import com.yurif.projeto.service.ConsumoService;
import com.yurif.projeto.service.HospedagemService;
import com.yurif.projeto.service.ProdutoService;

import java.math.BigDecimal;
import java.util.List;

public class PrincipalConsumo {

    private static final ConsumoService consumoService =
            new ConsumoService();

    private static final HospedagemService hospedagemService =
            new HospedagemService();

    private static final ProdutoService produtoService =
            new ProdutoService();

    public static void executar() {

        int opcao;

        do {
            System.out.println("\n=========== CONSUMOS ===========");
            System.out.println("1 - Registrar consumo");
            System.out.println("2 - Consultar consumos de uma hospedagem");
            System.out.println("3 - Listar todos os consumos");
            System.out.println("0 - Voltar");
            System.out.println("================================");

            opcao = Principal.lerInteiro("Escolha uma opção: ");

            try {
                switch (opcao) {
                    case 1:
                        registrar();
                        break;
                    case 2:
                        consultarPorHospedagem();
                        break;
                    case 3:
                        listarTodos();
                        break;
                    case 0:
                        break;
                    default:
                        System.out.println("Opção inválida.");
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }

        } while (opcao != 0);
    }

    private static void registrar() {

        System.out.println("\n--- Registrar consumo ---");

        List<Hospedagem> hospedagens =
                hospedagemService.recuperarAbertas();

        boolean encontrouHospedagem = false;

        System.out.println("Hospedagens disponíveis para consumo:");

        for (Hospedagem hospedagem : hospedagens) {

            if (hospedagem.getEntradaReal() != null
                    && hospedagem.getSaidaReal() == null
                    && hospedagem.getFatura() == null) {

                mostrarHospedagem(hospedagem);
                System.out.println("-----------------------------");

                encontrouHospedagem = true;
            }
        }

        if (!encontrouHospedagem) {
            System.out.println(
                    "Não existem hospedagens aptas a receber consumos."
            );
            return;
        }

        int hospedagemId = Principal.lerInteiro(
                "ID da hospedagem: "
        );

        List<Produto> produtos = produtoService.recuperarTodos();

        if (produtos.isEmpty()) {
            System.out.println("Não existem produtos cadastrados.");
            return;
        }

        System.out.println("\nProdutos cadastrados:");

        for (Produto produto : produtos) {
            System.out.println(
                    "ID: " + produto.getId()
                            + " | " + produto.getNome()
                            + " | R$ " + produto.getPreco()
            );
        }

        int produtoId = Principal.lerInteiro(
                "\nID do produto consumido: "
        );

        int quantidade = Principal.lerInteiro(
                "Quantidade consumida: "
        );

        Consumo consumo = consumoService.registrarConsumo(
                hospedagemId,
                produtoId,
                quantidade
        );

        System.out.println("\nConsumo registrado com sucesso!");
        mostrarConsumo(consumo);
    }

    private static void consultarPorHospedagem() {

        System.out.println("\n--- Consultar consumos ---");

        int hospedagemId = Principal.lerInteiro(
                "ID da hospedagem: "
        );

        List<Consumo> consumos =
                consumoService.recuperarPorHospedagem(hospedagemId);

        if (consumos.isEmpty()) {
            System.out.println(
                    "Não existem consumos registrados para essa hospedagem."
            );
            return;
        }

        BigDecimal total = consumoService.calcula_consumo(consumos);

        for (Consumo consumo : consumos) {
            mostrarConsumo(consumo);
            System.out.println("-----------------------------");
        }

        System.out.println("Total dos consumos: R$ " + total);
    }

    private static void listarTodos() {

        System.out.println("\n--- Todos os consumos ---");

        List<Consumo> consumos = consumoService.recuperarTodos();

        if (consumos.isEmpty()) {
            System.out.println("Não existem consumos cadastrados.");
            return;
        }

        for (Consumo consumo : consumos) {
            mostrarConsumo(consumo);
            System.out.println("-----------------------------");
        }
    }

    private static void mostrarHospedagem(Hospedagem hospedagem) {

        System.out.println("ID da hospedagem: " + hospedagem.getId());

        System.out.println(
                "Cliente: " + hospedagem.getCliente().getNome()
        );

        System.out.println(
                "Acomodação: " + hospedagem.getAcomodacao().getNumero()
        );

        System.out.println(
                "Entrada real: " + hospedagem.getEntradaReal()
        );
    }

    private static void mostrarConsumo(Consumo consumo) {

        System.out.println("ID do consumo: " + consumo.getId());

        System.out.println(
                "Hospedagem: " + consumo.getHospedagem().getId()
        );

        System.out.println(
                "Acomodação: "
                        + consumo.getHospedagem().getAcomodacao().getNumero()
        );

        System.out.println(
                "Produto: " + consumo.getProduto().getNome()
        );

        System.out.println("Quantidade: " + consumo.getQuantidade());

        System.out.println("Preço unitário na época: R$ " + consumo.getPreco());

        BigDecimal subtotal = consumo.getPreco().multiply(
                BigDecimal.valueOf(consumo.getQuantidade())
        );

        System.out.println("Subtotal: R$ " + subtotal);

        System.out.println("Data e hora: " + consumo.getDataHora());
    }
}
