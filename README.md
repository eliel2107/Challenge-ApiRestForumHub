# 🚀 FórumHub API - Challenge Back End Alura

Este repositório contém a **API RESTful do FórumHub**, um projeto desenvolvido como parte do *Challenge Back End* da Alura. A aplicação simula o back-end de um fórum de discussão, permitindo que usuários gerenciem tópicos, respostas e perfis de forma segura e estruturada.

---

## ✨ Badges

![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring](https://img.shields.io/badge/spring-%236DB33F.svg?style=for-the-badge&logo=spring&logoColor=white)
![MySQL](https://img.shields.io/badge/mysql-%2300f.svg?style=for-the-badge&logo=mysql&logoColor=white)
![JWT](https://img.shields.io/badge/JWT-black?style=for-the-badge&logo=JSON%20web%20tokens)
![Swagger](https://img.shields.io/badge/-Swagger-%23Clojure?style=for-the-badge&logo=swagger&logoColor=white)
![Maven](https://img.shields.io/badge/Apache%20Maven-C71A36?style=for-the-badge&logo=Apache%20Maven&logoColor=white)
![JUnit Tests](https://img.shields.io/badge/JUnit-Passing-brightgreen?style=for-the-badge&logo=testing-library)

---

## 📖 Sobre o Projeto

O **FórumHub** é uma API REST que simula o sistema de um fórum online, focando nas interações de criação e gerenciamento de tópicos de discussão. O projeto foi construído com **Spring Boot 3.3.2**, utilizando **Java 17**, e oferece um sistema completo de **CRUD**, autenticação com **JWT**, versionamento de banco com **Flyway**, e documentação com **Swagger**.

---

## 🧩 Funcionalidades Principais

- 🔐 **Autenticação de Usuários**
    - `POST /login`: Gera token JWT
    - Autenticação baseada em Bearer Token

- 👤 **Gerenciamento de Usuários**
    - `POST /usuarios`: Cadastro de novos usuários
    - `GET /usuarios/me`: Retorna dados do usuário autenticado

- 📌 **Gerenciamento de Tópicos**
    - `POST /topicos`: Cria um novo tópico
    - `GET /topicos`: Lista tópicos com paginação
    - `GET /topicos/{id}`: Detalha um tópico específico
    - `PUT /topicos/{id}`: Atualiza um tópico existente
    - `DELETE /topicos/{id}`: Exclusão lógica de um tópico

- 💬 **Gerenciamento de Respostas**
    - `POST /topicos/{idTopico}/respostas`: Adiciona resposta a um tópico
    - `GET /topicos/{idTopico}/respostas`: Lista respostas do tópico

- 📃 **Documentação da API**
    - Acessível via: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

---

## 🛠️ Tecnologias Utilizadas

- **Java 17** — Linguagem principal
- **Spring Boot 3.3.2** — Framework para aplicações web
- **Spring Web** — Criação dos endpoints REST
- **Spring Data JPA** — Comunicação com banco de dados
- **Spring Security** — Autenticação e autorização
- **JWT (java-jwt 4.4.0)** — Token seguro para autenticação
- **Flyway** — Migração e versionamento do banco
- **MySQL** — Banco de dados relacional
- **Maven** — Gerenciador de dependências
- **Lombok** — Redução de boilerplate
- **Swagger (springdoc-openapi 2.5.0)** — Documentação automática da API
- **JUnit** — Framework de testes
- **H2** — Banco de dados em memória para testes

---

## ▶️ Como Executar o Projeto

### ✅ Pré-requisitos

- [Java JDK 17+](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html)
- [Apache Maven](https://maven.apache.org/download.cgi)
- [MySQL Server 8+](https://dev.mysql.com/downloads/mysql/)
- Cliente REST: [Postman](https://www.postman.com/downloads/) ou [Insomnia](https://insomnia.rest/download)

### 🚦 Passos

1. **Clone o repositório:**

```bash
git clone https://github.com/eliel2107/Challenge-ApiRestForumHub.git
cd Challenge-ApiRestForumHub
```

2. **Crie o banco de dados no MySQL:**

```sql
CREATE DATABASE forumhub;
```

3. **Configure o arquivo `application.properties`:**

```properties
spring.application.name=forumhub
spring.datasource.url=jdbc:mysql://localhost/forumhub
spring.datasource.username=root
spring.datasource.password=sua-senha

spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

app.security.token.secret=sua-chave-secreta-jwt
```

4. **Execute o projeto:**

```bash
mvn spring-boot:run
```

A aplicação estará disponível em: [http://localhost:8080](http://localhost:8080)

5. **Documentação da API**  
   Acesse via navegador: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

6. **Para testar endpoints protegidos:**
- Faça login via `POST /login`
- Copie o token JWT retornado
- Clique em "Authorize" no Swagger e cole no formato:

```
Bearer SEU_TOKEN_JWT
```

---

## 📂 Estrutura do Projeto

```
src/
└── main/
    ├── java/br/com/eliel2107/APIRestforumHub/
    │   ├── controller/        # Endpoints REST
    │   │   ├── AutenticacaoController.java
    │   │   ├── RespostaController.java
    │   │   ├── TopicoController.java
    │   │   └── UsuarioController.java
    │   ├── dto/               # Data Transfer Objects
    │   ├── infra/             # Segurança e exceções
    │   ├── model/             # Entidades JPA
    │   │   ├── Resposta.java
    │   │   ├── StatusTopico.java
    │   │   ├── Topico.java
    │   │   └── Usuario.java
    │   ├── repository/        # Interfaces JPA
    │   └── ForumhubApplication.java
    └── resources/
        ├── db/migration/      # Scripts Flyway
        │   ├── V1__create-table-topicos.sql
        │   ├── V2__create-table-usuarios.sql
        │   ├── V3__insert-into-table-usuarios.sql
        │   └── V4__create-table-respostas.sql
        ├── application.properties
        └── application-test.properties
```

---

## ✅ Demonstração da Aplicação

### 🖥️ Execução no Terminal
![Execução no Terminal](Terminal.jpg)

### 🌐 Interface Swagger UI no Navegador
![Interface Swagger UI](Navegador.jpg)

---

## 🎯 Funcionalidades Implementadas

### 🔒 Sistema de Autenticação
- Autenticação via JWT (JSON Web Token)
- Endpoints protegidos com Spring Security
- Configuração personalizada de segurança

### 🗄️ Persistência de Dados
- Integração com MySQL
- Migrações automáticas via Flyway
- Validação de entidades com Bean Validation
- Relacionamentos JPA entre entidades

### 📊 API REST Completa
- Operações CRUD para tópicos, usuários e respostas
- Paginação e ordenação de resultados
- Status HTTP adequados para cada operação
- Tratamento de exceções personalizado

---

## 🧪 Testes

O projeto inclui testes automatizados com:
- **JUnit 5** para testes unitários
- **Spring Boot Test** para testes de integração  
- **H2 Database** para ambiente de testes
- **AssertJ** para asserções mais legíveis

Para executar os testes:
```bash
mvn test
```

---

## 📋 Endpoints da API

| Método | Endpoint | Descrição | Autenticação |
|--------|----------|-----------|--------------|
| POST | `/login` | Autenticação de usuário | ❌ |
| POST | `/usuarios` | Cadastro de usuário | ❌ |
| GET | `/topicos` | Listar tópicos | ✅ |
| POST | `/topicos` | Criar tópico | ✅ |
| GET | `/topicos/{id}` | Detalhar tópico | ✅ |
| PUT | `/topicos/{id}` | Atualizar tópico | ✅ |
| DELETE | `/topicos/{id}` | Deletar tópico | ✅ |
| POST | `/topicos/{id}/respostas` | Criar resposta | ✅ |
| GET | `/topicos/{id}/respostas` | Listar respostas | ✅ |

---

## 👨‍💻 Autor

<p align="center">
  <img src="https://readme-typing-svg.herokuapp.com/?font=Righteous&size=35&color=F7C52C&center=true&vCenter=true&width=700&height=70&lines=Olá,+sou+o+Eliel+Mesquita!;Desenvolvedor+Back-End;Apaixonado+por+Java+e+Spring;Sempre+Aprendendo..." alt="Typing SVG" />
</p>

<p align="center">
  Desenvolvido por <strong>Eliel</strong>
</p>

<p align="center">
  <a href="https://github.com/eliel2107" target="_blank">
    <img src="https://img.shields.io/badge/-GitHub-181717?style=for-the-badge&logo=github&logoColor=white" alt="GitHub">
  </a>
  &nbsp;
  <a href="https://www.linkedin.com/in/eliel-mesquita0799/)" target="_blank">
    <img src="https://img.shields.io/badge/-LinkedIn-%230077B5?style=for-the-badge&logo=linkedin&logoColor=white" alt="LinkedIn">
  </a>
</p>

Feito por **Eliel Mesquita Cunha**

---

## 🎓 Agradecimentos

Projeto desenvolvido durante o Challenge Back-End da Alura, como parte do aprendizado em desenvolvimento Java com Spring Boot. Um agradecimento especial à Alura pela oportunidade de colocar em prática os conhecimentos adquiridos durante o curso.

---

## 📄 Licença

Este projeto está sob a licença MIT. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.

---

<div align="center">

**⭐ Se este projeto te ajudou, considere dar uma estrela!**

</div>
