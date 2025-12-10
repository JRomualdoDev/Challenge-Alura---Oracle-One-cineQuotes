# CineQuotes API 🍿

![Status](https://img.shields.io/badge/status-em%20desenvolvimento-yellow)

API REST para armazenar e compartilhar frases marcantes de filmes e séries, desenvolvida como parte do programa ONE (Oracle Next Education) em parceria com a Alura.

## 🚀 Tecnologias Utilizadas

Este projeto foi construído com as seguintes tecnologias:

- **Java 17**: Versão LTS mais recente do Java.
- **Spring Boot 3**: Framework principal para criação da aplicação.
- **Spring Web**: Para criação de endpoints RESTful.
- **Spring Data JPA**: Para persistência de dados e comunicação com o banco.
- **PostgreSQL**: Banco de dados relacional para armazenamento das frases.
- **Maven**: Gerenciador de dependências e build do projeto.
- **Docker**: Para containerização da aplicação e do banco de dados, facilitando a configuração do ambiente.

## 🧠 O que foi aprendido

Durante o desenvolvimento deste projeto, foram aplicados e aprofundados os seguintes conceitos:

- **Desenvolvimento de APIs RESTful**: Criação de endpoints seguindo as melhores práticas do modelo REST.
- **Arquitetura em Camadas (Controller, Service, Repository)**: Separação de responsabilidades para um código mais limpo e manutenível.
- **Injeção de Dependências**: Utilização do mecanismo do Spring para gerenciar os componentes da aplicação.
- **Mapeamento Objeto-Relacional (ORM)**: Uso do JPA/Hibernate para mapear objetos Java para tabelas do banco de dados.
- **Padrão DTO (Data Transfer Object)**: Utilização de objetos para transferir dados entre as camadas da aplicação, especialmente na comunicação com o cliente.
- **Containerização com Docker**: Criação e gerenciamento de um ambiente de desenvolvimento consistente com Docker e Docker Compose.

---

## ⚙️ Como Executar o Projeto

Existem duas maneiras de executar a aplicação: utilizando Docker (método recomendado) ou configurando o ambiente localmente.

### 1. Com Docker (Recomendado)

Este é o método mais simples, pois o Docker cuida de toda a configuração do banco de dados.

**Pré-requisitos:**
- [Docker](https://www.docker.com/get-started)
- [Docker Compose](https://docs.docker.com/compose/install/)

**Passos:**

1.  Clone o repositório:
    ```bash
    git clone <url-do-seu-repositorio>
    cd cineQuotes
    ```

2.  Suba o container do PostgreSQL usando o Docker Compose. Isso irá criar e configurar o banco de dados automaticamente.
    ```bash
    docker-compose up -d
    ```
    O `-d` executa os containers em segundo plano.

3.  Execute a aplicação Spring Boot usando o Maven Wrapper:
    ```bash
    ./mvnw spring-boot:run
    ```

A aplicação estará disponível em `http://localhost:8080`.

### 2. Localmente (Sem Docker)

Se preferir não usar Docker, você precisará de uma instância do PostgreSQL rodando localmente.

**Pré-requisitos:**
- Java 17
- Maven
- PostgreSQL

**Passos:**

1.  Clone o repositório.
2.  Crie um banco de dados no PostgreSQL chamado `cinequote`.
3.  Crie um usuário (role) chamado `quote` com a senha `quote` e dê a ele permissões sobre o banco `cinequote`.
4.  Certifique-se de que as credenciais no arquivo `src/main/resources/application.properties` correspondem à sua configuração local.
5.  Execute a aplicação:
    ```bash
    ./mvnw spring-boot:run
    ```

---

## 🔧 Configuração do Ambiente

As configurações do banco de dados estão no arquivo `src/main/resources/application.properties`. Se você utilizou o Docker Compose, essas configurações já estão corretas.

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/cinequote
spring.datasource.username=quote
spring.datasource.password=quote
spring.jpa.hibernate.ddl-auto=update
```

---

## Endpoints da API

A API possui os seguintes endpoints disponíveis:

| Método HTTP | Path                  | Descrição                                         | Exemplo de Body (Request)                                                              |
|-------------|-----------------------|---------------------------------------------------|----------------------------------------------------------------------------------------|
| `GET`       | `/series/frases`      | Retorna uma frase aleatória de uma série salva.   | N/A                                                                                    |
| `POST`      | `/series`             | Cadastra uma nova frase de uma série no banco.    | `{ "titulo": "Breaking Bad", "poster": "url_poster", "frase": "I am the one who knocks!", "personagem": "Heisenberg" }` |


---

##  UML - Diagrama de Classes

O diagrama abaixo representa a arquitetura principal da aplicação, mostrando como as classes se relacionam.

```mermaid
classDiagram
    class SerieController {
        +SerieService serieService
        +getFrase() ResponseEntity~SerieDTO~
        +createSerie(SerieDTO) ResponseEntity~SerieDTO~
    }

    class SerieService {
        +SerieRepository serieRepository
        +getFrase() Serie
        +createSerie(SerieDTO) Serie
    }

    class SerieRepository {
        <<Interface>>
        +findRandomSerie() Serie
    }

    class Serie {
        -int id
        -String titulo
        -String poster
        -String frase
        -String personagem
    }

    class SerieDTO {
        <<record>>
        -String titulo
        -String poster
        -String frase
        -String personagem
    }

    SerieController --> SerieService : Utiliza
    SerieService --> SerieRepository : Utiliza
    SerieRepository "1" -- "1" Serie : Gerencia
    SerieService ..> SerieDTO : Converte para/de
    SerieController ..> SerieDTO : Recebe/Retorna
```

---
## 🌳 Estrutura do Projeto

O projeto está organizado da seguinte forma para manter uma arquitetura limpa e de fácil manutenção:

```
com.oracleOneG9.cineQuotes
│
├── controller/  # Camada de apresentação (endpoints REST)
│   └── SerieController.java
│
├── service/     # Camada de regras de negócio
│   └── SerieService.java
│
├── repository/  # Camada de acesso a dados (JPA)
│   └── SerieRepository.java
│
├── model/       # Entidades do banco de dados
│   └── Serie.java
│
├── DTO/          # Objetos de Transferência de Dados
│   └── SerieDTO.java
│
└── config/      # Configurações da aplicação (ex: CORS)
    └── CorsConfiguration.java
```
