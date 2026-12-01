# 🕯️ Lumier Store API

API REST para controle de **clientes, produtos e pedidos** de uma loja fictícia de velas aromáticas artesanais. Projeto da disciplina de Desenvolvimento Web Back-End (Uninter).

## 🛠️ Tecnologias

- Java 17+
- Spring Boot (Spring Web + Spring Data JPA)
- Banco relacional H2 (modo arquivo)
- Maven
- Testes com Postman

## 📁 Estrutura

```
src/main/java/com/lumier/lumierstore
├── controller   # endpoints REST
├── model        # entidades JPA (Cliente, Produto, Pedido)
└── repository   # acesso ao banco (Spring Data JPA)
```

## 🗂️ Modelo de dados

| Entidade | Campos |
|---|---|
| **Cliente** | id, nome, clienteDesde |
| **Produto** | id, nome, preco, estoque |
| **Pedido** | id, cliente, produto, quantidade |

Um cliente e um produto podem ter vários pedidos (relação N:1 no `Pedido`).

## 🔗 Endpoints

Disponíveis para `/clientes`, `/produtos` e `/pedidos`:

| Método | Rota | Ação |
|---|---|---|
| POST | `/{recurso}` | Criar |
| GET | `/{recurso}` | Listar todos |
| GET | `/{recurso}/{id}` | Consultar por ID |
| DELETE | `/{recurso}/{id}` | Apagar |

### Exemplos de JSON

**POST /clientes**
```json
{ "nome": "AnaJulia5269457", "clienteDesde": "2026-11-30" }
```

**POST /produtos**
```json
{ "nome": "Vela Aromática Lavanda", "preco": 39.90, "estoque": true }
```

**POST /pedidos**
```json
{ "cliente": { "id": 1 }, "produto": { "id": 1 }, "quantidade": 2 }
```

## ▶️ Como rodar

```bash
git clone https://github.com/naju-dias/lumierstore.git
cd lumierstore
./mvnw spring-boot:run      # Windows (PowerShell): .\mvnw spring-boot:run
```

A API sobe em `http://localhost:8080`.
O console do banco fica em `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:file:./data/lumierdb`, usuário `sa`, senha vazia).

## 👩‍💻 Autora

**Ana Julia Alves Dias**
