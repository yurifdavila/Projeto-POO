# Sistema de Gestão de Hospedagens

Aplicação de console para gerenciar operações básicas de um hotel: clientes, acomodações, reservas, consumos e fechamento de contas. Projeto acadêmico de Ciência da Computação na UFF, desenvolvido como prática inicial de Programação Orientada a Objetos com Java.

## Funcionalidades

- Cadastrar, consultar por CPF e listar clientes; cadastrar e listar acomodações e produtos.
- Reservar hospedagens vinculando cliente e acomodação, com verificação de conflito de datas.
- Registrar check-in e check-out, mantendo os horários previstos e reais.
- Registrar e consultar consumos por hospedagem, com quantidade e preço praticado.
- Fechar a conta e gerar uma fatura com o valor da hospedagem e dos consumos.
- Salvar e recuperar os dados localmente em `dados.dat`.

Os preços da diária e dos produtos são copiados para a hospedagem e para o consumo no momento do registro, preservando o valor cobrado mesmo que o preço atual mude.

## Organização

- `model`: entidades do domínio, como `Cliente`, `Acomodacao`, `Hospedagem`, `Produto`, `Consumo` e `Fatura`.
- `service`: regras de negócio e validações.
- `dao` e `dao/Impl`: acesso e armazenamento das entidades.
- `principal`: menus de console; `util`, `annotation` e `exception`: recursos de apoio.

## Tecnologias

Java 25, Maven, Apache Reflections (descoberta das implementações de DAO) e CoreJava Console (entrada de dados no terminal).

## Como executar

Requisitos: JDK 25 e Maven.

```bash
git clone https://github.com/yurifdavila/Projeto-POO.git
cd Projeto-POO
mvn clean compile
```

Após importar o `pom.xml` na IDE, execute `com.yurif.projeto.Principal`. O arquivo `dados.dat` é lido ao iniciar e atualizado ao sair do sistema.

## Contexto

Projeto desenvolvido para exercitar modelagem de classes, encapsulamento, relacionamentos entre entidades, organização em camadas e regras de negócio. É um projeto acadêmico em evolução, não um sistema de produção; esta versão não possui testes automatizados.
