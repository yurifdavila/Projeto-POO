
package com.yurif.projeto;

import com.yurif.projeto.dao.*;
import com.yurif.projeto.model.*;
import com.yurif.projeto.principal.*;
import com.yurif.projeto.util.FabricaDeDaos;

import corejava.Console;

import java.io.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Map;

public class Principal {

    private static final String ARQUIVO_DADOS = "dados.dat";
    private static final DateTimeFormatter FORMATO_DATA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public static void main(String[] args) {

        recuperarDados();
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
                    case 1 -> PrincipalCliente.executar();
                    case 2 -> PrincipalProduto.executar();
                    case 3 -> PrincipalAcomodacao.executar();
                    case 4 -> PrincipalHospedagem.executar();
                    case 5 -> PrincipalConsumo.executar();
                    case 6 -> PrincipalFatura.executar();
                    case 0 -> {
                        salvarDados();
                        System.out.println("Sistema encerrado.");
                    }
                    default -> System.out.println("Opção inválida.");
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }

        } while (opcao != 0);
    }

    private static void recuperarDados() {
        ClienteDao clienteDao = FabricaDeDaos.getDao(ClienteDao.class);
        ProdutoDao produtoDao = FabricaDeDaos.getDao(ProdutoDao.class);
        AcomodacaoDao acomodacaoDao = FabricaDeDaos.getDao(AcomodacaoDao.class);
        HospedagemDao hospedagemDao = FabricaDeDaos.getDao(HospedagemDao.class);
        ConsumoDao consumoDao = FabricaDeDaos.getDao(ConsumoDao.class);
        FaturaDao faturaDao = FabricaDeDaos.getDao(FaturaDao.class);

        try (FileInputStream fis = new FileInputStream(ARQUIVO_DADOS);
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            Map<Integer, Cliente> mapDeClientes = (Map<Integer, Cliente>) ois.readObject();
            int contadorCliente = ois.readInt();
            clienteDao.setMap(mapDeClientes);
            clienteDao.setContador(contadorCliente);

            Map<Integer, Produto> mapDeProdutos = (Map<Integer, Produto>) ois.readObject();
            int contadorProduto = ois.readInt();
            produtoDao.setMap(mapDeProdutos);
            produtoDao.setContador(contadorProduto);

            Map<Integer, Acomodacao> mapDeAcomodacoes = (Map<Integer, Acomodacao>) ois.readObject();
            int contadorAcomodacao = ois.readInt();
            acomodacaoDao.setMap(mapDeAcomodacoes);
            acomodacaoDao.setContador(contadorAcomodacao);

            Map<Integer, Hospedagem> mapDeHospedagens = (Map<Integer, Hospedagem>) ois.readObject();
            int contadorHospedagem = ois.readInt();
            hospedagemDao.setMap(mapDeHospedagens);
            hospedagemDao.setContador(contadorHospedagem);

            Map<Integer, Consumo> mapDeConsumos = (Map<Integer, Consumo>) ois.readObject();
            int contadorConsumo = ois.readInt();
            consumoDao.setMap(mapDeConsumos);
            consumoDao.setContador(contadorConsumo);

            Map<Integer, Fatura> mapDeFaturas = (Map<Integer, Fatura>) ois.readObject();
            int contadorFatura = ois.readInt();
            faturaDao.setMap(mapDeFaturas);
            faturaDao.setContador(contadorFatura);
        } catch (FileNotFoundException e) {
            System.out.println("Arquivo dados.dat não encontrado. Será criado ao sair.");
        } catch (IOException | ClassNotFoundException e) {
            throw new IllegalStateException("Não foi possível recuperar os dados.", e);
        }
    }

    private static void salvarDados() {
        ClienteDao clienteDao = FabricaDeDaos.getDao(ClienteDao.class);
        Map<Integer, Cliente> mapDeClientes = clienteDao.getMap();
        int contadorCliente = clienteDao.getContador();

        ProdutoDao produtoDao = FabricaDeDaos.getDao(ProdutoDao.class);
        Map<Integer, Produto> mapDeProdutos = produtoDao.getMap();
        int contadorProduto = produtoDao.getContador();

        AcomodacaoDao acomodacaoDao = FabricaDeDaos.getDao(AcomodacaoDao.class);
        Map<Integer, Acomodacao> mapDeAcomodacoes = acomodacaoDao.getMap();
        int contadorAcomodacao = acomodacaoDao.getContador();

        HospedagemDao hospedagemDao = FabricaDeDaos.getDao(HospedagemDao.class);
        Map<Integer, Hospedagem> mapDeHospedagens = hospedagemDao.getMap();
        int contadorHospedagem = hospedagemDao.getContador();

        ConsumoDao consumoDao = FabricaDeDaos.getDao(ConsumoDao.class);
        Map<Integer, Consumo> mapDeConsumos = consumoDao.getMap();
        int contadorConsumo = consumoDao.getContador();

        FaturaDao faturaDao = FabricaDeDaos.getDao(FaturaDao.class);
        Map<Integer, Fatura> mapDeFaturas = faturaDao.getMap();
        int contadorFatura = faturaDao.getContador();

        try (FileOutputStream fos = new FileOutputStream(ARQUIVO_DADOS);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(mapDeClientes);
            oos.writeInt(contadorCliente);
            oos.writeObject(mapDeProdutos);
            oos.writeInt(contadorProduto);
            oos.writeObject(mapDeAcomodacoes);
            oos.writeInt(contadorAcomodacao);
            oos.writeObject(mapDeHospedagens);
            oos.writeInt(contadorHospedagem);
            oos.writeObject(mapDeConsumos);
            oos.writeInt(contadorConsumo);
            oos.writeObject(mapDeFaturas);
            oos.writeInt(contadorFatura);
        } catch (IOException e) {
            throw new IllegalStateException("Não foi possível salvar os dados.", e);
        }
    }

    public static String lerTexto(String mensagem) {
        return Console.readLine(mensagem).trim();
    }

    public static int lerInteiro(String mensagem) {
        while (true) {
            try {
                return Integer.parseInt(Console.readLine(mensagem).trim());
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
                return LocalDateTime.parse(
                        Console.readLine(mensagem).trim(), FORMATO_DATA);
            } catch (DateTimeParseException e) {
                System.out.println(
                        "Data inválida. Utilize o formato dd/MM/yyyy HH:mm."
                );
            }
        }
    }
}
