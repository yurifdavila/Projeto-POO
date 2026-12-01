
package com.yurif.projeto.principal;

import com.yurif.projeto.Principal;
import com.yurif.projeto.model.Acomodacao;
import com.yurif.projeto.service.AcomodacaoService;

import java.math.BigDecimal;
import java.util.List;

public class PrincipalAcomodacao {

    private static final AcomodacaoService acomodacaoService =
            new AcomodacaoService();

    public static void executar() {

        int opcao;

        do {
            System.out.println("\n======== ACOMODAÇÕES ========");
            System.out.println("1 - Cadastrar acomodação");
            System.out.println("2 - Listar acomodações");
            System.out.println("0 - Voltar");
            System.out.println("=============================");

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

        System.out.println("\n--- Cadastro de acomodação ---");

        String numero = Principal.lerTexto("Número da acomodação: ");
        BigDecimal preco = Principal.lerDecimal("Preço da diária: R$ ");

        Acomodacao acomodacao = new Acomodacao(numero, preco);

        Acomodacao cadastrada = acomodacaoService.cadastrar(acomodacao);

        System.out.println(
                "Acomodação cadastrada com sucesso. ID: "
                        + cadastrada.getId()
        );
    }

    private static void listar() {

        System.out.println("\n--- Lista de acomodações ---");

        List<Acomodacao> acomodacoes =
                acomodacaoService.recuperarTodos();

        if (acomodacoes.isEmpty()) {
            System.out.println("Não existem acomodações cadastradas.");
            return;
        }

        for (Acomodacao acomodacao : acomodacoes) {
            System.out.println("ID: " + acomodacao.getId());
            System.out.println("Número: " + acomodacao.getNumero());
            System.out.println(
                    "Preço da diária: R$ "
                            + acomodacao.getPrecoDiaria()
            );
            System.out.println("-----------------------------");
        }
    }
}
