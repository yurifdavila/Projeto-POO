
package com.yurif.projeto;

import com.yurif.projeto.principal.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import corejava.Console;

public class Principal {



    private static final DateTimeFormatter FORMATO_DATA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public static void main(String[] args) {

        int opcao;

        do {
            System.out.println("\n========== SISTEMA DO HOTEL ==========");
            System.out.println("1 - Clientes");
            System.out.println("2 - Produtos");
            System.out.println("3 - Acomodações");
            System.out.println("4 - Hospedagens");
            System.out.println("5 - Consumos");
            System.out.println("6 - Faturas");
            System.out.println("0 - Sair");
            System.out.println("======================================");

            opcao = lerInteiro("Escolha uma opção: ");

            try {
                switch (opcao) {
                    case 1:
                        PrincipalCliente.executar();
                        break;
                    case 2:
                        PrincipalProduto.executar();
                        break;
                    case 3:
                        PrincipalAcomodacao.executar();
                        break;
                    case 4:
                        PrincipalHospedagem.executar();
                        break;
                    case 5:
                        PrincipalConsumo.executar();
                        break;
                    case 6:
                        PrincipalFatura.executar();
                        break;
                    case 0:
                        System.out.println("Sistema encerrado.");
                        break;
                    default:
                        System.out.println("Opção inválida.");
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }

        } while (opcao != 0);
    }

    public static String lerTexto(String mensagem) {
        return Console.readLine(mensagem).trim();
    }

    public static int lerInteiro(String mensagem) {
        while (true) {
            try {
                return Integer.parseInt(
                        Console.readLine(mensagem).trim()
                );
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro válido.");
            }
        }
    }

    public static BigDecimal lerDecimal(String mensagem) {
        while (true) {
            try {
                String valor = Console.readLine(mensagem)
                        .trim()
                        .replace(",", ".");

                return new BigDecimal(valor);

            } catch (NumberFormatException e) {
                System.out.println("Digite um valor monetário válido.");
            }
        }
    }

    public static LocalDateTime lerDataHora(String mensagem) {
        while (true) {
            try {
                String valor = Console.readLine(mensagem).trim();

                return LocalDateTime.parse(valor, FORMATO_DATA);

            } catch (Exception e) {
                System.out.println(
                        "Data inválida. Utilize o formato dd/MM/yyyy HH:mm."
                );
            }
        }
    }

    public static void aguardarEnter() {
        Console.readLine("Pressione ENTER para continuar.");
    }
}
