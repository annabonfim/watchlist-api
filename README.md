# 🎬 Watchlist API

Backend da aplicação **Watchlist**, desenvolvido com **Java + Spring Boot**, responsável por gerenciar os itens da lista de filmes e séries.

A API permite:

- ➕ adicionar novos itens à watchlist
- 📋 listar todos os itens cadastrados
- 🔍 buscar um item pelo ID
- ✅ atualizar o status de assistido / não assistido

---

## ✨ Funcionalidades

- Cadastro de filmes e séries na watchlist
- Listagem completa dos itens salvos
- Consulta de item por ID
- Atualização do status `watched`
- Persistência de dados com banco H2

---

## 🛠️ Tecnologias utilizadas

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Lombok

---

## ▶️ Como rodar o projeto

### 1. Clone o repositório

```bash
git clone https://github.com/annabonfim/watchlist-api.git
cd watchlist-api
```

### 2. Abra o projeto na sua IDE

Você pode abrir o projeto em IDEs como:

- IntelliJ IDEA
- VS Code
- Eclipse

### 3. Rode a aplicação

Execute a classe principal do projeto Spring Boot.

A API ficará disponível em:

```bash
http://localhost:8080
```

---

## 🔌 Endpoints principais

### Listar todos os itens

```http
GET /watchlists
```

### Buscar item por ID

```http
GET /watchlists/{id}
```

### Criar novo item

```http
POST /watchlists
```

Exemplo de body:

```json
{
  "title": "Dune",
  "whereToWatch": "Max",
  "watched": false
}
```

### Atualizar status de assistido / não assistido

```http
PATCH /watchlists/{id}
```

Exemplo de body:

```json
{
  "watched": true
}
```

ou

```json
{
  "watched": false
}
```

---

## 🗃️ Banco de dados

O projeto utiliza **H2 Database** para persistência.

Dependendo da configuração do `application.properties`, o banco pode estar em memória ou em arquivo local.

Se a configuração estiver em memória, os dados serão perdidos ao reiniciar a aplicação.

---

## 📁 Estrutura básica do projeto

```bash
src/
 └── main/
     └── java/
         └── br/com/fiap/watchlistapi/
             ├── Watchlist.java
             ├── WatchlistController.java
             ├── WatchlistService.java
             ├── WatchlistRepository.java
             └── WatchlistApiApplication.java
```

---

## 📌 Observações

- O frontend consome esta API localmente.
- O endpoint base utilizado pelo frontend é:

```bash
http://localhost:8080/watchlists
```

- Para integração completa com o frontend, o backend deve estar rodando localmente antes de iniciar a aplicação Angular.

Repositório do frontend:  
[watchlist-web](https://github.com/annabonfim/watchlist-web)

---

## 🚀 Objetivo do projeto

Este projeto foi desenvolvido com foco em praticar:

- criação de API REST com Spring Boot
- organização em camadas (`Controller`, `Service`, `Repository`)
- integração com banco de dados
- comunicação entre frontend e backend
- atualização parcial de recursos com `PATCH`

---
