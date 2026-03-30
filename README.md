# Sistema de Gestão de Despesas

Este é um projeto de **Gestão de Despesas** desenvolvido em Java utilizando o framework Spring Boot. O objetivo do sistema é permitir o cadastro e a consulta de despesas, ajudando no controle financeiro.

## 🚀 Tecnologias Utilizadas

- **Java 17**
- **Spring Boot 4.0.3**
- **Spring Data JPA**: Para persistência de dados.
- **H2 Database**: Banco de dados em memória para desenvolvimento e testes.
- **Lombok**: Para redução de código boilerplate (Getters, Setters, etc).
- **Maven**: Gerenciador de dependências.

## 🏗️ Estrutura do Projeto

O projeto segue uma organização baseada em casos de uso (Use Cases) e camadas:

- `controller`: Contém os endpoints da API (ex: `GestaoController`).
- `useCases`: Contém a lógica de negócio da aplicação (`CadastroDespesaUseCase`, `BuscarDespesaUseCase`).
- `entity`: Define o modelo de dados (`GestaoEntity`).
- `repository`: Interfaces para comunicação com o banco de dados.
- `custom_messages`: Possivelmente mensagens personalizadas para exceções ou respostas.

## 📊 Modelo de Dados (Entidade Gestão)

A entidade principal `GestaoEntity` possui os seguintes campos:

- `id`: Identificador único (UUID).
- `descricao`: Descrição da despesa.
- `data`: Data em que a despesa ocorreu.
- `valor`: Valor monetário da despesa.
- `categoria`: Categoria da despesa (ex: Alimentação, Transporte).
- `email`: E-mail do usuário responsável.
- `data_criacao`: Data de registro no sistema (gerada automaticamente).

## 🛠️ Como Executar

1. **Pré-requisitos**:
   - Ter o Java 17 instalado.
   - Ter o Maven instalado.

2. **Clonar o repositório**:
   ```bash
   git clone <url-do-repositorio>
   ```

3. **Executar a aplicação**:
   Navegue até a raiz do projeto e execute:
   ```bash
   ./mvnw spring-boot:run
   ```

4. **Acessar o Banco de Dados (H2 Console)**:
   O console do H2 pode ser acessado em `http://localhost:8080/h2-console` (verificar configurações no `application.properties`).

## 🛣️ Endpoints (Resumo)

Baseado nos casos de uso, o sistema permite:
- **Cadastrar Despesa**: Registro de novas movimentações.
- **Buscar Despesa**: Consulta de despesas existentes.
