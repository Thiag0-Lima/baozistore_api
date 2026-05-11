# Baozi Store API

API REST simples para gerenciar clientes, produtos e pedidos de uma loja de comida asiática. Trabalho feito para a faculdade Uninter, no curso de engenharia de Software como forma de testar e me desenvolver como desenvolvedor Java desenvolvendo uma API Rest.

## Requisitos

Você precisa ter instalado no seu computador:

- **Java 17** ou superior
  - [Download Java JDK](https://www.oracle.com/java/technologies/downloads/)
  - Verifique a instalação com: `java -version`

- **Maven** (ferramenta para compilar o projeto)
  - [Download Maven](https://maven.apache.org/download.cgi)
  - Verifique a instalação com: `mvn -version`

- **Git** (opcional, para clonar o repositório)

## Como rodar o programa

### 1. Abra o terminal/prompt de comando

### 2. Acesse a pasta do projeto

```bash
cd caminho/para/baozistore
```

### 3. Compile o projeto

```bash
mvn clean install
```

Isso vai:
- Fazer download de todas as dependências necessárias
- Compilar o código Java
- Preparar tudo para rodar

### 4. Inicie a aplicação

```bash
mvn spring-boot:run
```

Você verá mensagens no console. Quando ver algo como:
```
Started BaozistoreApplication in X seconds
```

Significa que o programa está rodando! ✅

### 5. Teste a API

A API estará disponível em: `http://localhost:8081`

**Exemplos de endpoints:**

- **Listar todos os clientes:** `GET http://localhost:8081/clientes`
- **Criar um cliente:** `POST http://localhost:8081/clientes`
- **Listar produtos:** `GET http://localhost:8081/produtos`
- **Listar pedidos:** `GET http://localhost:8081/pedidos`

### 6. Parar a aplicação

Aperte `Ctrl + C` no terminal

---

## Dependências do projeto

O projeto usa as seguintes bibliotecas (tudo é instalado automaticamente):

- **Spring Boot 3.2.0** - Framework para criar APIs REST
- **Spring Data JPA** - Facilita trabalhar com banco de dados
- **H2 Database** - Banco de dados em memória (dados somem ao fechar)
- **Spring Validation** - Validação de dados

## Banco de dados

O projeto usa um banco **H2 em memória**, que significa:

✅ Não precisa instalar nada
✅ Dados são criados automaticamente
❌ Quando você fecha o programa, os dados desaparecem

Isso é perfeito para testes e desenvolvimento!

## Testando a API

### Opção 1: Usando o Postman

Existe um arquivo `Baozi_Store_API.postman_collection.json` que você pode importar no Postman para testar todos os endpoints.

### Opção 2: Usando CURL no terminal

```bash
# Criar um cliente
curl -X POST http://localhost:8081/clientes \
  -H "Content-Type: application/json" \
  -d '{"nome":"João","clienteDesde":"2024-01-15"}'

# Listar clientes
curl http://localhost:8081/clientes
```

### Opção 3: Usando o console H2

Abra seu navegador e vá para: `http://localhost:8081/h2-console`

- **JDBC URL:** `jdbc:h2:mem:baozistore`
- **User:** `sa`
- **Password:** (deixe vazio)

## Estrutura do projeto

```
baozistore/
├── src/main/java/com/baozistore/
│   ├── BaozistoreApplication.java    # Classe principal
│   ├── model/                         # Classes de dados (Cliente, Produto, Pedido)
│   ├── controller/                    # Endpoints da API
│   └── repository/                    # Acesso ao banco de dados
├── src/main/resources/
│   └── application.properties         # Configurações
├── pom.xml                            # Arquivo do Maven (dependências)
└── README.md                          # Este arquivo
```

## Solução de problemas

### "Comando maven não encontrado"
Instale o Maven e adicione ao PATH, ou use a versão embutida com `./mvnw` (Linux/Mac) ou `mvnw.cmd` (Windows)

### "Porta 8081 já está em uso"
A porta está ocupada. Mude em `application.properties`:
```properties
server.port=8082
```
Ou simplesmente mate a porta com o processo anterior

### "Nenhuma versão do Java encontrada"
Instale o Java 17 ou superior e adicione ao PATH do seu sistema

---

**Dúvidas ou problemas?** Verifique o console da aplicação para mensagens de erro! 🚀
