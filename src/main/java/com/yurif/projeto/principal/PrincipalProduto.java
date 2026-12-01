
package com.yurif.projeto.principal;

import com.yurif.projeto.Principal;
import com.yurif.projeto.model.Produto;
import com.yurif.projeto.service.ProdutoService;

import java.math.BigDecimal;
import java.util.List;

public class PrincipalProduto {

    private static final ProdutoService produtoService =
            new ProdutoService();

    public static void executar() {

        int opcao;

        do {
            System.out.println("\n========== PRODUTOS ==========");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("0 - Voltar");
            System.out.println("==============================");

            opcao = Principal.lerInteiro("Escolha uma opção: ");

            try {
                switch (opcao) {
                    case 1:
                        cadastrar();
                        break;
                    case 2:
                        listar();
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

    private static void cadastrar() {

        System.out.println("\n--- Cadastro de produto ---");

        String nome = Principal.lerTexto("Nome do produto: ");
        BigDecimal preco = Principal.lerDecimal("Preço: R$ ");

        Produto produto = new Produto(nome, preco);

        Produto cadastrado = produtoService.cadastrar(produto);

        System.out.println(
                "Produto cadastrado com sucesso. ID: "
                        + cadastrado.getId()
        );
    }

    private static void listar() {

        System.out.println("\n--- Lista de produtos ---");

        List<Produto> produtos = produtoService.recuperarTodos();

        if (produtos.isEmpty()) {
            System.out.println("Não existem produtos cadastrados.");
            return;
        }

        for (Produto produto : produtos) {
            System.out.println("ID: " + produto.getId());
            System.out.println("Nome: " + produto.getNome());
            System.out.println("Preço: R$ " + produto.getPreco());
            System.out.println("-----------------------------");
        }
    }
}
