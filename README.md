# 📌 cadastro-de-clientes-api-spring

API REST em **Spring Boot** para cadastro e autenticação de clientes, incluindo gerenciamento básico (listar, buscar, editar, deletar) e autenticação via JWT.

---

## 🚀 Funcionalidades

- Cadastro de Cliente (nome, data de nascimento, idade calculada).
- Autenticação com JWT (login e cadastro de usuário).
- Segurança: autorização de rotas com base no papel (`ROLE_USER`, `ROLE_ADMIN`).
- Endpoints CRUD: operações completas para a entidade Cliente.

---

## 🛠️ Tecnologias

- Java com Spring Boot (Spring Web, Spring Security, Spring Data JPA).
- JWT para autenticação sem estado.
- Banco de dados PostgreSQL configurado via `application.properties`.
- Documentação interativa com Swagger/OpenAPI.

---

## ⚙️ Como rodar o projeto

### Pré-requisitos
- JDK 17+
- Maven ou Gradle

### Executar localmente via Maven

```bash
git clone https://github.com/eloisapsl/cadastro-de-clientes-api-spring.git
cd cadastro-de-clientes-api-spring
./mvnw spring-boot:run
```
ou
```bash
mvn spring-boot:run
```

A aplicação estará ativa por padrão em:
👉 `http://localhost:8080`

## 📡 Endpoints disponíveis

### 🔑 Autenticação

| Método |	Rota |	Descrição |
| ------ | ---------------- | ---------------------|
| POST |	/api/auth/cadastro |	Cadastra novo usuário |
| POST	| /api/auth/login |	Realiza login e retorna JWT |

### 👤 Clientes

| Método |	Rota |	Descrição |
| ------ | ---------------- | ---------------------|
| GET |	/api/clientes |	Lista todos os clientes (retorna idade calculada) |
| GET |	/api/clientes/id/{id} |	Busca cliente por ID |
| GET	| /api/clientes/nome/{nome} |	Busca cliente por nome |
| POST | /api/clientes	| Cadastra cliente |
| PUT |	/api/clientes/{id} |	Atualiza cliente |
| DELETE |	/api/clientes/{id}	| Deleta cliente |

⚠️ As rotas de clientes estão protegidas por JWT e só acessíveis a usuários com as roles esperadas (ROLE_ADMIN, etc.).

## 📖 Swagger / OpenAPI

Acesse a documentação interativa do Swagger em:

`http://localhost:8080/swagger-ui.html`


ou

`http://localhost:8080/swagger-ui/index.html`

## 🤯 Desafios enfrentados
- Ambientação no ecossistema Spring + Java: Entender como funcionam as injeções de dependências, anotações, reutilização de código, etc.
- Entender como o Spring Data JPA é aplicado na abstração de dados foi um dos motivos que me levou a optar por utilizar um banco de dados local, trazendo maior aprendizado e proximidade a aplicações reais em Spring. O mapeamento de entidades, tabelas, relacionamentos foi um dos desafios que enfrentei pois na faculdade fui apresentada a conceitos mais amplos da POO, então entender como o desacoplamento de classes é importante foi valioso.
- O pior de todos: Spring Security. Aplicações Java + Spring são referenciais quando falamos de segurança, mas não tinha noção da complexidade envolvida na construção da dita segurança em uma aplicação real. O Spring Security foi um grande quebra-cabeças que com certeza não teria desvendado sozinha (na verdade, até teria, mas em um tempo considerável). Com o auxílio de video-aulas e a própria documentação do Spring consegui implementar de forma eficiente as rotas de autenticação do usuário, e a geração e validação de tokens JWT.
- Entender como a arquitetura MVC realiza a passagem de dados e comunicação entre as camadas da aplicação. Admito que o formato de organização escolhido por mim não segue necessariamente uma lógica real de aplicações MVC, mas consegui entender bem o papel de um DTO, um serviço, um controlador e um repositório e como essas camadas conseguem otimizar uma aplicação.

## ✅ Considerações Finais

- Senhas de usuários são armazenadas com BCrypt.

- Idade do cliente é calculada dinamicamente com base na data de nascimento.

- Rotas protegidas exigem autenticação JWT.

- Projeto pode servir como base para sistemas maiores usando Spring Security + JWT + Swagger.
