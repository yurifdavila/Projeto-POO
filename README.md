# Sistema de Gerenciamento de Hospedagens

Projeto acadêmico desenvolvido em **Java 21** para a disciplina de **Programação Orientada a Objetos**, do curso de Ciência da Computação da Universidade Federal Fluminense (UFF).

## 1. Sobre o projeto

O projeto consiste no desenvolvimento de um sistema simplificado para gerenciamento de hospedagens hoteleiras, contemplando clientes, acomodações, produtos, hospedagens e consumos.

A aplicação tem como objetivo praticar conceitos de orientação a objetos, organização em camadas, encapsulamento, relacionamentos entre entidades e persistência de dados em memória.

## 2. Funcionalidades previstas

- Cadastro e consulta de clientes.
- Cadastro e consulta de acomodações e seus preços.
- Cadastro e consulta de produtos.
- Registro de hospedagens, com entradas e saídas previstas e reais.
- Verificação de conflitos de reservas e disponibilidade de acomodações.
- Registro de consumos vinculados a hospedagens.
- Cálculo dos valores de hospedagens e consumos.

*As funcionalidades estão em desenvolvimento; nem todas estão implementadas.*

## 3. Modelo de domínio

O sistema possui cinco entidades principais:

- **Cliente:** dados cadastrais do hóspede.
- **Acomodacao:** identificação do quarto e preço da diária.
- **Produto:** nome e preço unitário.
- **Hospedagem:** associação entre cliente e acomodação, com datas previstas e reais.
- **Consumo:** registro de produto consumido durante uma hospedagem.

## 4. Organização do projeto

O código está organizado no pacote `com.yurif.projeto`:

- `model`: entidades do domínio.
- `dao`: interfaces de acesso aos dados.
- `dao.Impl`: implementações dos DAOs.
- `service`: serviços e regras de negócio.
- `util`: classes auxiliares.
- `annotation`: anotações personalizadas.
- `Principal.java`: ponto de entrada da aplicação.

## 5. Tecnologias

- Java 21
- Maven
- Apache Commons Lang
- Reflections
- IntelliJ IDEA

## 6. Como executar

**Pré-requisitos:** JDK 21 e Maven instalados.

Clone o repositório:

```bash
git clone <URL_DO_REPOSITORIO>
```

Acesse a pasta do projeto:

```bash
cd <NOME_DA_PASTA>
```

Compile o projeto:

```bash
mvn clean compile
```

A classe principal está localizada em `com.yurif.projeto.Principal` e pode ser executada pela IDE.

## 7. Estado do desenvolvimento

O projeto encontra-se em desenvolvimento. As entidades do domínio já foram iniciadas, assim como a estrutura de acesso a dados. As implementações específicas dos DAOs, os serviços e as regras de negócio ainda precisam ser desenvolvidos.

## 8. Contexto acadêmico

Trabalho desenvolvido para a disciplina de **Programação Orientada a Objetos**, na graduação em Ciência da Computação da **Universidade Federal Fluminense (UFF)**.

O desenvolvimento busca aplicar, na prática, os conceitos estudados ao longo da disciplina.
