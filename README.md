# 📝 Safe Notes API – Spring Boot, JWT, OAuth2 & Spring Security

O **Safe Notes** é uma **API REST segura para gerenciamento de notas pessoais**, desenvolvida com **Spring Boot** e **Spring Security**, com foco na implementação prática de uma **arquitetura moderna de autenticação baseada em JWT, controle de acesso por papéis (RBAC) e gestão segura de sessões via refresh tokens**, seguindo padrões corporativos de segurança.

---

## 🔐 Visão Geral da Segurança

- O projeto implementa uma arquitetura completa de autenticação e autorização stateless, cobrindo:
  - Geração e validação de JWT (JSON Web Tokens)
  - Gerenciamento de Refresh Tokens persistidos
  - Controle de acesso baseado em RBAC (Role-Based Access Control)
  - Proteção total dos endpoints via Spring Security
  - Integração com OAuth2 Resource Server
  - Assinatura e validação criptográfica via chave pública e privada (RSA)
- O objetivo foi construir uma base sólida de segurança, escalável e alinhada às melhores práticas utilizadas em sistemas corporativos.  
 

---

## 🚀 Funcionalidades

- 🔑 Autenticação & Sessão 
  - Login com Access Token + Refresh Token
  - Renovação segura de sessão
  - Logout individual e global
  - Revogação ativa de tokens
- 🛡️ Autorização & Controle de Acesso
  - RBAC
  - Proteção total dos endpoints via JWT
  - Arquitetura 100% stateless
  - Filtros de segurança customizados
- 📝 Gestão de Notas
  - Criação, leitura, atualização e exclusão de notas
  - Endpoints totalmente protegidos
- 👤 Gestão de Usuários
  - Cadastro e autenticação
  - Associação de roles
  - Controle refinado de permissões
---

## 🧠 Arquitetura de Autenticação

O Safe Notes adota uma **arquitetura moderna baseada em tokens**, garantindo **segurança, escalabilidade e desacoplamento entre cliente e servidor.**

### JWT – JSON Web Token
- Tokens assinados digitalmente
- Expiração curta do access token
- Validação automática nas requisições

### Refresh Token Persistido
- Armazenado no banco
- Permite renovação segura e revogação ativa de sessões

---

## 🔐 Criptografia Assimétrica – RSA
O projeto utiliza criptografia assimétrica RSA para assinatura e validação dos tokens JWT.
- Chave privada: assinatura dos tokens
- Chave pública: validação da autenticidade
- Benefícios
  - Alta segurança criptográfica
  - Garantia de integridade
  - Arquitetura stateless
  - Escalabilidade horizontal

---

## 🔐 RBAC – Controle de Acesso
Controle de acesso baseado em papéis:
- Roles
  - USER
  - ADMIN
- Benefícios
  - Organização clara das permissões
  - Segurança centralizada
  - Facilidade de manutenção

---

## 📐 Modelagem e Recursos JPA

Entidades
- User
- Role
- Scope
- Note
- RefreshToken

Relacionamentos utilizados:
- `@ManyToMany` (User ↔ Note)
- `@OneToMany` (User ↔ Role, User ↔ RefreshToken)

Arquitetura:
- Controller
- Service
- Repository
- DTO
- Config

---

## 🛡️ Segurança

- Spring Security 6
- OAuth2 Resource Server (JWT)
- Senhas criptografadas com **BCrypt**
- Filtros customizados
- Arquitetura stateless

---

## 🛠️ Tecnologias Utilizadas

- Java 21+
- Spring Boot
- Spring Security
- OAuth2 Resource Server
- Spring Data JPA
- SQL Server
- Docker & Docker Compose
- Lombok
- Maven
- BCrypt Password Encoder

---

## ⚙️ Requisitos para rodar o projeto

### Opção 1 – Usando Docker (recomendado)

O projeto já possui um `docker-compose.yml` para subir o banco MySQL:

```bash
docker compose up -d
```
### Opção 2 – Banco local
Ter o MySQL instalado

Criar um banco chamado safenotesdb

Ajustar o application.properties conforme seu ambiente

## 🚀 Como rodar

### 1️⃣ Subir o banco de dados com Docker

O projeto utiliza MySQL via Docker. Antes de iniciar a aplicação, suba o container:

```bash
docker compose up -d
```
### 2️⃣ Rodar a aplicação Spring Boot
Com o Maven instalado:

```bash
./mvnw spring-boot:run
```

Ou rode diretamente pela sua IDE (ex: IntelliJ IDEA).

---

Desenvolvido por Henrique Lindman ✨
