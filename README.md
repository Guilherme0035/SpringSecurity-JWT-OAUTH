# 🐦 Twitter Simplificado — Autenticação e Autorização com Spring Security 6 + JWT


Este projeto foi desenvolvido como parte de um estudo prático sobre Spring Security 6, JWT (JSON Web Token) e controle granular de acesso em aplicações Spring Boot modernas.
A ideia é implementar um sistema completo de autenticação e autorização, criando uma API que simula funcionalidades básicas de um “Twitter Simplificado”.


O objetivo principal é aprender na prática:

Como configurar Spring Security 6 do zero
Como gerar e validar tokens JWT
Como implementar controle de acesso baseado em ROLES
Como proteger endpoints usando @PreAuthorize
Como persistir usuários e perfis em um banco MySQL
Como estruturar uma API segura, escalável e moderna

## Tecnologias Utilizadas

- **Spring Boot 3**
- **Spring Security 6**
- **JWT (Json Web Token)**
- **Spring Data JPA**
- **MySQL**
- **Maven**


## Praticas e Funcionalidades adotadas

- **Cadastro de usuários**
- **Autenticação via JWT**
- **Geração e validação de tokens**
- **Controle de acesso baseado em ROLES (USER / ADMIN)**
- **Proteção de endpoints com @PreAuthorize, SecurityFilterChain, AuthenticationManager**
- **Persistência completa no MySQL**
- **Estruturação de services, controllers e entidades seguindo princípios SOLID, DRY e KISS**


### Endpoints Principais

- **POST CRIAÇÃO DE USUÁRIO**
- `http://localhost:8080/users` - Criar usuário

- **POST LOGIN USUÁRIO**
- `http://localhost:8080/login` - Logar usuário

- **POST CRIAÇÃO DE TWEET**
- `http://localhost:8080/tweet` - Criar tweet

- - **PUT TWEET**
- `http://localhost:8080/tweet/id` - Atualizar tweet

- - **DELETE TWEET**
- `http://localhost:8080/tweet/id` - Deletar tweet

## Como Rodar a Aplicação

1. **Clone o repositório:**
 - git clone https://github.com/Guilherme0035/SpringSecurity-JWT-OAUTH.git

2. **Entrar na pasta:**
 - cd SpringSecurity

3. **Compile a aplicação:**
 - mvn spring-boot:run
