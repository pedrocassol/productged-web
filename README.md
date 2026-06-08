# ProductGED Web

Sistema web de gestao de produtos desenvolvido durante a disciplina de **Programacao Orientada a Objetos para Web I**.

O projeto foi construido em aula, junto com o professor, com o objetivo de praticar conceitos de desenvolvimento web em Java, organizacao em camadas, persistencia com banco de dados e uso de Servlets/JSP.

## Sobre o projeto

O **ProductGED Web** permite cadastrar usuarios, realizar login e gerenciar produtos em uma interface web simples. A aplicacao utiliza Servlets como controllers, JSP para as paginas, classes de service para regras de negocio e DAOs para acesso ao banco PostgreSQL.

## Funcionalidades

- Cadastro de usuarios
- Login e logout com sessao
- Listagem de produtos
- Cadastro de produtos
- Edicao de produtos
- Exclusao de produtos
- Integracao com PostgreSQL via JDBC

## Tecnologias utilizadas

- Java
- Jakarta Servlet
- JSP
- JSTL
- JDBC
- PostgreSQL
- Maven
- HTML e CSS

## Estrutura do projeto

```text
src/main/java
+-- controller   # Servlets da aplicacao
+-- dao          # Acesso ao banco de dados
+-- model        # Classes de modelo
+-- service      # Regras de negocio

src/main/webapp
+-- css          # Arquivos de estilo
+-- images       # Imagens do sistema
+-- index.jsp    # Tela de login
+-- WEB-INF/pages
    +-- cadastro.jsp
    +-- produtos.jsp
    +-- includes
```

## Banco de dados

Crie um banco PostgreSQL chamado `gestao-produtos`.

```sql
CREATE DATABASE "gestao-produtos";
```

Depois, crie as tabelas:

```sql
CREATE TABLE usuario (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    senha VARCHAR(100) NOT NULL,
    ativo BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE produto (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    descricao VARCHAR(255),
    preco NUMERIC(10, 2) NOT NULL,
    quantidade INTEGER NOT NULL
);
```

A conexao com o banco esta configurada em:

```text
src/main/java/dao/ConexaoDB.java
```

Configuracao atual:

```text
URL: jdbc:postgresql://localhost:5432/gestao-produtos
Usuario: postgres
Senha: 1234
```

Caso necessario, altere esses dados conforme o PostgreSQL instalado na sua maquina.

## Como executar

1. Clone o repositorio:

```bash
git clone https://github.com/seu-usuario/productged-web.git
```

2. Entre na pasta do projeto:

```bash
cd productged-web
```

3. Configure o banco de dados PostgreSQL conforme a secao anterior.

4. Gere o arquivo `.war` com Maven:

```bash
mvn clean package
```

5. Publique o arquivo gerado em um servidor de aplicacao compatavel com Servlets, como Apache Tomcat.

O arquivo sera gerado em:

```text
target/gestao-produtos.war
```

## Observacoes

Este projeto tem finalidade academica e foi desenvolvido como parte das atividades da disciplina de **Programacao Orientada a Objetos para Web I**.

## Autor

Desenvolvido em aula, junto com o professor.
