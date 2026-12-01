
package com.yurif.projeto.principal;

import com.yurif.projeto.Principal;
import com.yurif.projeto.model.Hospedagem;
import com.yurif.projeto.service.HospedagemService;

import java.time.LocalDateTime;
import java.util.List;

public class PrincipalHospedagem {

    private static final HospedagemService hospedagemService =
            new HospedagemService();

    public static void executar() {

        int opcao;

        do {
            System.out.println("\n========= HOSPEDAGENS =========");
            System.out.println("1 - Reservar hospedagem");
            System.out.println("2 - Registrar check-in");
            System.out.println("3 - Registrar check-out");
            System.out.println("4 - Listar hospedagens");
            System.out.println("5 - Listar hospedagens abertas");
            System.out.println("0 - Voltar");
            System.out.println("===============================");

            opcao = Principal.lerInteiro("Escolha uma opção: ");

            try {
                switch (opcao) {
                    case 1:
                        reservar();
                        break;
                    case 2:
                        registrarEntrada();
                        break;
                    case 3:
                        registrarSaida();
                        break;
                    case 4:
                        listarTodas();
                        break;
                    case 5:
                        listarAbertas();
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

    private static void reservar() {

        System.out.println("\n--- Reserva de hospedagem ---");

        String cpf = Principal.lerTexto("CPF do cliente: ");

        String numeroAcomodacao =
                Principal.lerTexto("Número da acomodação: ");

        System.out.println(
                "Informe as datas no formato dd/MM/yyyy HH:mm."
        );

        LocalDateTime entrada = Principal.lerDataHora(
                "Entrada prevista: "
        );

        LocalDateTime saida = Principal.lerDataHora(
                "Saída prevista: "
        );

        Hospedagem hospedagem = hospedagemService.reservarHospedagem(
                cpf,
                numeroAcomodacao,
                entrada,
                saida
        );

        System.out.println("Hospedagem reservada com sucesso!");
        mostrarHospedagem(hospedagem);
    }

    private static void registrarEntrada() {

        System.out.println("\n--- Registrar check-in ---");

        listarAbertas();

        int id = Principal.lerInteiro(
                "\nInforme o ID da hospedagem: "
        );

        Hospedagem hospedagem =
                hospedagemService.registrarEntrada(id);

        System.out.println("Check-in registrado com sucesso.");
        mostrarHospedagem(hospedagem);
    }

    private static void registrarSaida() {

        System.out.println("\n--- Registrar check-out ---");

        List<Hospedagem> hospedagens =
                hospedagemService.recuperarAbertas();

        boolean encontrou = false;

        for (Hospedagem hospedagem : hospedagens) {
            if (hospedagem.getEntradaReal() != null) {
                mostrarHospedagem(hospedagem);
                System.out.println("-----------------------------");
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Não existem hospedagens com check-in realizado.");
            return;
        }

        int id = Principal.lerInteiro(
                "\nInforme o ID da hospedagem: "
        );

        Hospedagem hospedagem =
                hospedagemService.registrarSaida(id);

        System.out.println("Check-out registrado com sucesso.");
        mostrarHospedagem(hospedagem);
    }

    private static void listarTodas() {

        System.out.println("\n--- Todas as hospedagens ---");

        List<Hospedagem> hospedagens =
                hospedagemService.recuperarTodos();

        if (hospedagens.isEmpty()) {
            System.out.println("Não existem hospedagens cadastradas.");
            return;
        }

        for (Hospedagem hospedagem : hospedagens) {
            mostrarHospedagem(hospedagem);
            System.out.println("-----------------------------");
        }
    }

    private static void listarAbertas() {

        System.out.println("\n--- Hospedagens abertas ---");

        List<Hospedagem> hospedagens =
                hospedagemService.recuperarAbertas();

        if (hospedagens.isEmpty()) {
            System.out.println("Não existem hospedagens abertas.");
            return;
        }

        for (Hospedagem hospedagem : hospedagens) {
            mostrarHospedagem(hospedagem);
            System.out.println("-----------------------------");
        }
    }

    private static void mostrarHospedagem(Hospedagem hospedagem) {

        System.out.println("ID: " + hospedagem.getId());

        if (hospedagem.getCliente() != null) {
            System.out.println(
                    "Cliente: " + hospedagem.getCliente().getNome()
            );
            System.out.println(
                    "CPF: " + hospedagem.getCliente().getCpf()
            );
        }

        if (hospedagem.getAcomodacao() != null) {
            System.out.println(
                    "Acomodação: "
                            + hospedagem.getAcomodacao().getNumero()
            );
        }

        System.out.println(
                "Diária contratada: R$ " + hospedagem.getPrecoDiaria()
        );

        System.out.println(
                "Entrada prevista: " + hospedagem.getEntradaPrevista()
        );

        System.out.println(
                "Saída prevista: " + hospedagem.getSaidaPrevista()
        );

        System.out.println(
                "Entrada real: " + hospedagem.getEntradaReal()
        );

        System.out.println(
                "Saída real: " + hospedagem.getSaidaReal()
        );

        if (hospedagem.getSaidaReal() == null) {
            System.out.println("Situação: ABERTA");
        } else {
            System.out.println("Situação: ENCERRADA");
        }
    }
}
