# 🚀 FórumHub API - Challenge Back End Alura

<p align="center">
  <img src="image.png" alt="FórumHub Banner" width="800"/>
</p>

Este repositório contém a **API RESTful do FórumHub**, um projeto desenvolvido como parte do *Challenge Back End* da Alura.  
A aplicação simula o back-end de um fórum de discussão, permitindo que usuários gerenciem tópicos, respostas e perfis de forma segura e estruturada.

---

## 📑 Sumário

- [Badges](#-badges)  
- [Sobre o Projeto](#-sobre-o-projeto)  
- [Funcionalidades](#-funcionalidades-principais)  
- [Tecnologias](#️-tecnologias-utilizadas)  
- [Como Executar](#️-como-executar-o-projeto)  
- [Estrutura do Projeto](#-estrutura-do-projeto)  
- [Demonstração](#-demonstração-da-aplicação)  
- [Exemplo de Uso da API](#-exemplo-de-uso-da-api)  
- [Testes](#-testes)  
- [Endpoints](#-endpoints-da-api)  
- [Roadmap](#-roadmap)  
- [Contribuição](#-contribuição)  
- [Autor](#-autor)  
- [Agradecimentos](#-agradecimentos)  
- [Licença](#-licença)  

---

## ✨ Badges

![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring](https://img.shields.io/badge/spring-%236DB33F.svg?style=for-the-badge&logo=spring&logoColor=white)
![MySQL](https://img.shields.io/badge/mysql-%2300f.svg?style=for-the-badge&logo=mysql&logoColor=white)
![JWT](https://img.shields.io/badge/JWT-black?style=for-the-badge&logo=JSON%20web%20tokens)
![Swagger](https://img.shields.io/badge/-Swagger-%23Clojure?style=for-the-badge&logo=swagger&logoColor=white)
![Maven](https://img.shields.io/badge/Apache%20Maven-C71A36?style=for-the-badge&logo=Apache%20Maven&logoColor=white)
![JUnit Tests](https://img.shields.io/badge/JUnit-Passing-brightgreen?style=for-the-badge&logo=testing-library)
![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)
![Build](https://img.shields.io/badge/build-passing-brightgreen)

---

## 📖 Sobre o Projeto

O **FórumHub** é uma API REST que simula o sistema de um fórum online, focando nas interações de criação e gerenciamento de tópicos de discussão.  
O projeto foi construído com **Spring Boot 3.3.2**, utilizando **Java 17**, e oferece:  

- Sistema completo de **CRUD**  
- Autenticação com **JWT**  
- Versionamento de banco com **Flyway**  
- Documentação automática com **Swagger**  

---

## 🧩 Funcionalidades Principais

- 🔐 **Autenticação de Usuários**
- 👤 **Cadastro e gerenciamento de perfis**
- 📌 **CRUD completo de tópicos**
- 💬 **Respostas a tópicos**
- 📃 **Documentação interativa via Swagger**

---

## 🛠️ Tecnologias Utilizadas

- **Java 17**  
- **Spring Boot 3.3.2**  
- **Spring Web / Spring Security / Spring Data JPA**  
- **JWT (java-jwt 4.4.0)**  
- **MySQL + Flyway**  
- **Maven**  
- **Lombok**  
- **Swagger (springdoc-openapi 2.5.0)**  
- **JUnit + H2**  

---

## ▶️ Como Executar o Projeto

1. Clone o repositório  
2. Crie o banco de dados `forumhub` no MySQL  
3. Configure o arquivo `application.properties`  
4. Execute o projeto com:  
   ```bash
   mvn spring-boot:run
   ```  
5. Acesse a API em: [http://localhost:8080](http://localhost:8080)  
6. Documentação Swagger: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)  

---

## 📂 Estrutura do Projeto

```
src/
└── main/
    ├── java/br/com/eliel2107/APIRestforumHub/
    │   ├── controller/        
    │   ├── dto/               
    │   ├── infra/             
    │   ├── model/             
    │   ├── repository/        
    │   └── ForumhubApplication.java
    └── resources/
        ├── db/migration/      
        ├── application.properties
        └── application-test.properties
```

---

## ✅ Demonstração da Aplicação

- Execução no terminal:  
  ![Execução no Terminal](Terminal.jpg)

- Interface no navegador (Swagger):  
  ![Interface Swagger UI](Navegador.jpg)

---

## 📌 Exemplo de Uso da API

### Criar Tópico

**Request**:
```http
POST /topicos
Content-Type: application/json
Authorization: Bearer <token>

{
  "titulo": "Como usar Spring Boot?",
  "mensagem": "Estou iniciando no Spring Boot, alguém pode me ajudar?",
  "autorId": 1
}
```

**Response**:
```json
{
  "id": 10,
  "titulo": "Como usar Spring Boot?",
  "mensagem": "Estou iniciando no Spring Boot, alguém pode me ajudar?",
  "dataCriacao": "2025-08-18T15:32:00",
  "status": "ABERTO",
  "autor": "Eliel"
}
```

---

## 🧪 Testes

- **JUnit 5** + **Spring Boot Test**  
- Banco em memória com **H2**  
- Execução dos testes:  
  ```bash
  mvn test
  ```

---

## 📋 Endpoints da API

| Método | Endpoint | Descrição | Autenticação |
|--------|----------|-----------|--------------|
| POST | `/login` | Autenticar usuário | ❌ |
| POST | `/usuarios` | Criar usuário | ❌ |
| GET | `/topicos` | Listar tópicos | ✅ |
| POST | `/topicos` | Criar tópico | ✅ |
| GET | `/topicos/{id}` | Detalhar tópico | ✅ |
| PUT | `/topicos/{id}` | Atualizar tópico | ✅ |
| DELETE | `/topicos/{id}` | Deletar tópico | ✅ |
| POST | `/topicos/{id}/respostas` | Criar resposta | ✅ |
| GET | `/topicos/{id}/respostas` | Listar respostas | ✅ |

---

## 🚀 Roadmap

- [ ] Deploy em nuvem (Heroku/AWS)  
- [ ] CI/CD com GitHub Actions  
- [ ] Melhorar cobertura de testes  
- [ ] Adicionar cache com Redis  

---

## 🤝 Contribuição

1. Faça um **fork** do projeto  
2. Crie uma branch (`git checkout -b feature/nova-funcionalidade`)  
3. Commit suas mudanças (`git commit -m 'feat: nova funcionalidade'`)  
4. Push para a branch (`git push origin feature/nova-funcionalidade`)  
5. Abra um **Pull Request**  

---

## 👨‍💻 Autor

<p align="center">
  <img src="https://readme-typing-svg.herokuapp.com/?font=Righteous&size=35&color=F7C52C&center=true&vCenter=true&width=700&height=70&lines=Olá,+sou+o+Eliel+Mesquita!;Desenvolvedor+Back-End;Apaixonado+por+Java+e+Spring;Sempre+Aprendendo..." alt="Typing SVG" />
</p>

<p align="center">
  Desenvolvido por <strong>Eliel Mesquita Cunha</strong>
</p>

<p align="center">
  <a href="https://github.com/eliel2107" target="_blank">
    <img src="https://img.shields.io/badge/-GitHub-181717?style=for-the-badge&logo=github&logoColor=white">
  </a>
  &nbsp;
  <a href="https://www.linkedin.com/in/eliel-mesquita0799/" target="_blank">
    <img src="https://img.shields.io/badge/-LinkedIn-%230077B5?style=for-the-badge&logo=linkedin&logoColor=white">
  </a>
</p>

---

## 🎓 Agradecimentos

Projeto desenvolvido durante o *Challenge Back-End da Alura*.  
Agradecimento especial à **Alura** pela oportunidade de aplicar os conhecimentos adquiridos em Java e Spring Boot.  

---

## 📄 Licença

Este projeto está sob a licença MIT.  
Veja o arquivo [LICENSE](LICENSE) para mais detalhes.  

---

<div align="center">

**⭐ Se este projeto te ajudou, considere dar uma estrela!**

</div>
