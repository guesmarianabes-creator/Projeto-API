# API de Produtos de Tecnologia — Spring Boot

## Como executar

1. Abra a pasta `tecnologia-api` no IntelliJ IDEA
2. Aguarde o Maven baixar as dependências
3. Execute `TecnologiaApiApplication.java`
4. API disponível em: `http://localhost:8080`

---

## Endpoints

| Método | URL               | Descrição                  |
|--------|-------------------|----------------------------|
| POST   | /produtos         | Cadastrar um produto       |
| GET    | /produtos         | Listar todos os produtos   |

---

## Campos do Produto

| Campo             | Tipo    | Obrigatório | Regra                      |
|-------------------|---------|-------------|----------------------------|
| codigo            | Long    | Automático  | Gerado pela API            |
| nome              | String  | ✅ Sim      | Não pode ser vazio         |
| descricao         | String  | ✅ Sim      | Não pode ser vazia         |
| preco             | Double  | ✅ Sim      | Deve ser maior que R$ 0,01 |
| quantidadeEstoque | Integer | ✅ Sim      | Não pode ser negativo      |
| marca             | String  | ✅ Sim      | Não pode ser vazia         |
| categoria         | String  | ✅ Sim      | Não pode ser vazia         |

---

## Testando no Thunder Client

### POST /produtos — Cadastrar produto

**URL:** `http://localhost:8080/produtos`
**Método:** POST
**Header:** `Content-Type: application/json`

---

**Produto 1 — Smartphone**
```json
{
    "nome": "iPhone 15 Pro",
    "descricao": "Smartphone Apple, chip A17 Pro, câmera 48MP, tela 6.1 polegadas",
    "preco": 8999.90,
    "quantidadeEstoque": 15,
    "marca": "Apple",
    "categoria": "Smartphone"
}
```

**Produto 2 — Notebook**
```json
{
    "nome": "MacBook Pro M3",
    "descricao": "Notebook Apple, chip M3, 16GB RAM, 512GB SSD, tela 14 polegadas",
    "preco": 14999.00,
    "quantidadeEstoque": 8,
    "marca": "Apple",
    "categoria": "Notebook"
}
```

**Produto 3 — Smartphone**
```json
{
    "nome": "Galaxy S24 Ultra",
    "descricao": "Smartphone Samsung, Snapdragon 8 Gen 3, câmera 200MP, S Pen inclusa",
    "preco": 7499.00,
    "quantidadeEstoque": 20,
    "marca": "Samsung",
    "categoria": "Smartphone"
}
```

**Produto 4 — Fone de Ouvido**
```json
{
    "nome": "AirPods Pro 2",
    "descricao": "Fone com cancelamento de ruído ativo, chip H2, até 30h de bateria",
    "preco": 2199.90,
    "quantidadeEstoque": 30,
    "marca": "Apple",
    "categoria": "Audio"
}
```

**Produto 5 — Console**
```json
{
    "nome": "PlayStation 5",
    "descricao": "Console Sony com SSD ultrarrápido, ray tracing e controle DualSense",
    "preco": 3999.90,
    "quantidadeEstoque": 6,
    "marca": "Sony",
    "categoria": "Console"
}
```

---

### GET /produtos — Listar todos

**URL:** `http://localhost:8080/produtos`
**Método:** GET

**Resposta esperada (200 OK):**
```json
[
    {
        "codigo": 1,
        "nome": "iPhone 15 Pro",
        "descricao": "Smartphone Apple, chip A17 Pro, câmera 48MP, tela 6.1 polegadas",
        "preco": 8999.90,
        "quantidadeEstoque": 15,
        "marca": "Apple",
        "categoria": "Smartphone"
    }
]
```

---

## Desafio Extra — Testes de Validação

### Campos vazios → 400 Bad Request
```json
{
    "nome": "",
    "descricao": "",
    "preco": 0,
    "quantidadeEstoque": -1,
    "marca": "",
    "categoria": ""
}
```

**Resposta:**
```json
{
    "nome": "O nome do produto é obrigatório",
    "descricao": "A descrição do produto é obrigatória",
    "preco": "O preço deve ser maior que zero",
    "quantidadeEstoque": "A quantidade em estoque não pode ser negativa",
    "marca": "A marca é obrigatória",
    "categoria": "A categoria é obrigatória"
}
```
