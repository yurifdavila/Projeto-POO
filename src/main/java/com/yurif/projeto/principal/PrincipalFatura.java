
package com.yurif.projeto.principal;

import com.yurif.projeto.Principal;
import com.yurif.projeto.model.Fatura;
import com.yurif.projeto.model.Hospedagem;
import com.yurif.projeto.service.ClienteService;
import com.yurif.projeto.service.FaturaService;
import com.yurif.projeto.service.HospedagemService;

import java.util.List;

public class PrincipalFatura {

    private static final FaturaService faturaService =
            new FaturaService();

    private static final ClienteService clienteService =
            new ClienteService();

    private static final HospedagemService hospedagemService =
            new HospedagemService();

    public static void executar() {

        int opcao;

        do {
            System.out.println("\n============ FATURAS ============");
            System.out.println("1 - Fechar conta de uma hospedagem");
            System.out.println("0 - Voltar");
            System.out.println("=================================");

            opcao = Principal.lerInteiro("Escolha uma opção: ");

            try {
                switch (opcao) {
                    case 1:
                        fecharConta();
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

    private static void fecharConta() {

        System.out.println("\n--- Fechamento de conta ---");

        String cpf = Principal.lerTexto(
                "Informe o CPF do cliente: "
        );

        if (clienteService.recuperar(cpf).isEmpty()) {
            System.out.println("Cliente não encontrado.");
            return;
        }

        List<Hospedagem> hospedagens =
                hospedagemService.recuperarPorCliente(cpf);

        hospedagens = hospedagens.stream()
                .filter(h -> h.getEntradaReal() != null)
                .filter(h -> h.getFatura() == null)
                .toList();

        if (hospedagens.isEmpty()) {
            System.out.println(
                    "Esse cliente não possui hospedagens abertas."
            );
            return;
        }

        System.out.println("\nHospedagens abertas do cliente:");

        for (Hospedagem hospedagem : hospedagens) {
            mostrarHospedagem(hospedagem);
            System.out.println("-----------------------------");
        }

        int hospedagemId = Principal.lerInteiro(
                "\nInforme o ID da hospedagem que deseja fechar: "
        );

        boolean hospedagemPertenceAoCliente = false;

        for (Hospedagem hospedagem : hospedagens) {
            if (hospedagem.getId() == hospedagemId) {
                hospedagemPertenceAoCliente = true;
                break;
            }
        }

        if (!hospedagemPertenceAoCliente) {
            System.out.println(
                    "O ID informado não pertence às hospedagens abertas desse cliente."
            );
            return;
        }

        Fatura fatura = faturaService.fecharConta(hospedagemId);

        System.out.println("\nConta fechada com sucesso!");
        System.out.println("Fatura gerada:");

        System.out.println("ID da fatura: " + fatura.getId());

        System.out.println(
                "Cliente: " + fatura.getHospedagem().getCliente().getNome()
        );

        System.out.println(
                "Acomodação: "
                        + fatura.getHospedagem().getAcomodacao().getNumero()
        );

        System.out.println(
                "Valor pago: R$ " + fatura.getValorPago()
        );

        System.out.println(
                "Data e hora do pagamento: " + fatura.getDataPagamento()
        );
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
    }
}
