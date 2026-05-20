# ☕ Coffeeshop API

API REST para gerenciamento de cafeterias e seus itens de menu.
Projeto desenvolvido para o **3º Checkpoint de DevOps Tools & Cloud Computing — FIAP**.

## 📋 Sobre o projeto

Sistema de gestão de cafeterias com 2 entidades principais relacionadas:

- **CoffeeShop** — representa uma cafeteria (nome, endereço, cidade)
- **MenuItem** — representa um item do cardápio (nome, descrição, preço, categoria) vinculado a uma cafeteria

Relacionamento: **1 CoffeeShop → muitos MenuItems** (One-to-Many com FK e CASCADE delete).

## 🛠 Stack

- **Java 21**
- **Spring Boot 3.4** (Web, Data JPA, Validation, Actuator)
- **PostgreSQL 16** (produção) / H2 (testes)
- **Flyway** — migrations versionadas
- **Gradle** — build tool
- **JUnit 5** — testes automatizados
- **Springdoc OpenAPI** — documentação Swagger UI
- **Docker** — containerização

## 🚀 Como rodar localmente

### Opção 1: Docker Compose (recomendado)

```bash
docker-compose up --build
```

A API ficará disponível em `http://localhost:8080`.

### Opção 2: Postgres local + Gradle

```bash
# 1. Sobe o Postgres
docker-compose up -d postgres

# 2. Roda a aplicação
./gradlew bootRun

# Ou: ./gradlew bootJar && java -jar build/libs/coffeeshop-api.jar
```

### Opção 3: Rodar testes

```bash
./gradlew test
```

Os testes usam **H2 in-memory**, não precisam de Postgres.

## 📍 Endpoints

| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/api/shops` | Lista todas as cafeterias |
| GET | `/api/shops/{id}` | Busca cafeteria por id |
| GET | `/api/shops/{id}/menu-items` | Lista itens de uma cafeteria |
| POST | `/api/shops` | Cria nova cafeteria |
| PUT | `/api/shops/{id}` | Atualiza cafeteria |
| DELETE | `/api/shops/{id}` | Remove cafeteria |
| GET | `/api/items` | Lista todos os itens |
| GET | `/api/items/{id}` | Busca item por id |
| POST | `/api/items` | Cria novo item |
| PUT | `/api/items/{id}` | Atualiza item |
| DELETE | `/api/items/{id}` | Remove item |

### Documentação interativa

Após subir a aplicação, acesse:

- **Swagger UI:** http://localhost:8080/swagger-ui.html
- **OpenAPI spec:** http://localhost:8080/v3/api-docs
- **Health check:** http://localhost:8080/actuator/health

## 📦 Exemplos de payloads

### Criar cafeteria

```bash
curl -X POST http://localhost:8080/api/shops \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Brew & Co",
    "address": "Rua Augusta, 1500",
    "city": "São Paulo"
  }'
```

### Criar item de menu

```bash
curl -X POST http://localhost:8080/api/items \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Cappuccino",
    "description": "Espresso com leite vaporizado",
    "price": 12.00,
    "category": "COFFEE",
    "coffeeShopId": 1
  }'
```

Categorias válidas: `COFFEE`, `TEA`, `PASTRY`, `DESSERT`, `OTHER`.

## 🗄 Banco de dados

O schema é gerenciado por **Flyway** com 3 migrations versionadas:

```
src/main/resources/db/migration/
├── V1__create_coffee_shops.sql
├── V2__create_menu_items.sql
└── V3__seed_initial_data.sql
```

O arquivo `script.sql` na raiz consolida o DDL completo (atende requisito do CP).

### Configuração de produção (Azure)

A aplicação lê as credenciais do banco de variáveis de ambiente:

```
DATABASE_URL       (ex: jdbc:postgresql://servidor.postgres.database.azure.com:5432/coffeeshop)
DATABASE_USERNAME
DATABASE_PASSWORD
```

## 🧪 Testes

Suite de 6 testes JUnit cobrindo:

- Smoke test do contexto Spring
- Construção e propriedades das entidades CoffeeShop e MenuItem
- Validação do relacionamento entre entidades
- Enum Category
- Lógica de negócio simples

```bash
./gradlew test
```

Output esperado: `BUILD SUCCESSFUL — 6 tests passed`.

## 🐳 Docker

### Build da imagem

```bash
docker build -t coffeeshop-api .
```

### Run standalone (sem compose)

```bash
docker run -p 8080:8080 \
  -e DATABASE_URL=jdbc:postgresql://host.docker.internal:5432/coffeeshop \
  -e DATABASE_USERNAME=coffeeshop_user \
  -e DATABASE_PASSWORD=changeme \
  coffeeshop-api
```

## 📁 Estrutura do projeto

```
coffeeshop-api/
├── build.gradle                       # Dependências e build config
├── settings.gradle                    # Nome do projeto
├── Dockerfile                         # Imagem multi-stage
├── docker-compose.yml                 # Stack local (api + postgres)
├── script.sql                         # DDL consolidado (CP3)
├── azure-pipelines.yml                # Pipeline CI/CD (será criado na Fase 4)
├── README.md
├── .gitignore
└── src/
    ├── main/
    │   ├── java/br/com/fiap/coffeeshop/
    │   │   ├── CoffeeshopApiApplication.java
    │   │   ├── controller/            # REST controllers
    │   │   ├── service/               # Regras de negócio
    │   │   ├── repository/            # JPA repositories
    │   │   ├── entity/                # Entidades JPA
    │   │   ├── dto/                   # Records de request/response
    │   │   └── exception/             # Exceptions + handler global
    │   └── resources/
    │       ├── application.properties
    │       └── db/migration/          # Flyway migrations
    └── test/
        ├── java/br/com/fiap/coffeeshop/
        │   └── CoffeeshopApiApplicationTests.java
        └── resources/
            └── application-test.properties
```

## 📜 Licença

Projeto acadêmico — FIAP 2026.
