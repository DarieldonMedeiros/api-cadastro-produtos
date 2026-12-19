# API de Cadastro de Produtos

API REST simples em Spring Boot para cadastrar e consultar produtos de uma papelaria, com persistência em arquivo local usando banco H2.

## Tecnologias

* Java 25
* Spring Boot 3.5.16
* Spring Web, JDBC e Validation
* H2 Database (arquivo local)
* Maven

## Como executar

Na pasta do projeto, execute:

```bash
mvn spring-boot:run
```

A aplicação sobe em `http://127.0.0.1:8080` e cria automaticamente o arquivo de banco `catalogo-local.mv.db` com a tabela `produto`.

## Endpoints

### Cadastrar produto

* **POST** `/produtos`
* **Body (JSON):**

  ```json
  {
    "nome": "Caderno",
    "centavos": 1290
  }
  ```
* **Regras:** `nome` não pode ser vazio (máx. 80 caracteres) e `centavos` deve ser maior que zero.
* **Resposta:** `201 Created` com o produto salvo e seu `id` (UUID).

### Listar produtos

* **GET** `/produtos`
* **Resposta:** `200 OK` com a lista de produtos ordenada por `nome` e `id`.

## Testes rápidos

No **Linux/macOS/Bash**:

```bash
# Cadastro
curl -i http://127.0.0.1:8080/produtos \
  -H 'Content-Type: application/json' \
  -d '{"nome":"Caderno","centavos":1290}'

# Consulta
curl -s http://127.0.0.1:8080/produtos
```

No **Windows (PowerShell)**:

```powershell
# Cadastro
curl.exe -i http://127.0.0.1:8080/produtos -H "Content-Type: application/json" -d '{\"nome\":\"Caderno\",\"centavos\":1290}'

# Consulta
curl.exe -s http://127.0.0.1:8080/produtos
```

Para validar a persistência, pare a aplicação (`Ctrl+C`), inicie novamente com `mvn spring-boot:run` e faça um novo `GET /produtos`.