
package com.yurif.projeto.principal;

import com.yurif.projeto.Principal;
import com.yurif.projeto.model.Cliente;
import com.yurif.projeto.service.ClienteService;

import java.util.List;
import java.util.Optional;

public class PrincipalCliente {

    private static final ClienteService clienteService =
            new ClienteService();

    public static void executar() {

        int opcao;

        do {
            System.out.println("\n========== CLIENTES ==========");
            System.out.println("1 - Cadastrar cliente");
            System.out.println("2 - Consultar cliente por CPF");
            System.out.println("3 - Listar clientes");
            System.out.println("0 - Voltar");
            System.out.println("==============================");

            opcao = Principal.lerInteiro("Escolha uma opção: ");

            try {
                switch (opcao) {
                    case 1:
                        cadastrar();
                        break;
                    case 2:
                        consultar();
                        break;
                    case 3:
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

        System.out.println("\n--- Cadastro de cliente ---");

        String cpf = Principal.lerTexto("CPF: ");
        Optional<Cliente> clienteExistente = clienteService.recuperar(cpf);

        if (clienteExistente.isPresent()) {
            System.out.println("Esse CPF já está cadastrado.");
            System.out.println("Recuperando o cliente existente:");

            mostrarCliente(clienteExistente.get());

            return;
        }
        String nome = Principal.lerTexto("Nome: ");
        String endereco = Principal.lerTexto("Endereço: ");
        String telefone = Principal.lerTexto("Telefone: ");
        String email = Principal.lerTexto("E-mail: ");

        Cliente cliente = new Cliente(
                cpf,
                nome,
                endereco,
                telefone,
                email
        );

        Cliente cadastrado = clienteService.cadastrar(cliente);

        System.out.println(
                "Cliente cadastrado com sucesso. ID: "
                        + cadastrado.getId()
        );
    }

    private static void consultar() {

        System.out.println("\n--- Consulta de cliente ---");

        String cpf = Principal.lerTexto("Informe o CPF: ");

        Optional<Cliente> resultado = clienteService.recuperar(cpf);

        if (resultado.isEmpty()) {
            System.out.println("Cliente não encontrado.");
            return;
        }

        mostrarCliente(resultado.get());
    }

    private static void listar() {

        System.out.println("\n--- Lista de clientes ---");

        List<Cliente> clientes = clienteService.recuperarTodos();

        if (clientes.isEmpty()) {
            System.out.println("Não existem clientes cadastrados.");
            return;
        }

        for (Cliente cliente : clientes) {
            mostrarCliente(cliente);
            System.out.println("-----------------------------");
        }
    }

    private static void mostrarCliente(Cliente cliente) {

        System.out.println("ID: " + cliente.getId());
        System.out.println("CPF: " + cliente.getCpf());
        System.out.println("Nome: " + cliente.getNome());
        System.out.println("Endereço: " + cliente.getEndereco());
        System.out.println("Telefone: " + cliente.getTelefone());
        System.out.println("E-mail: " + cliente.getEmail());
    }
}
