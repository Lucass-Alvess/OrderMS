# OrderMS (Order Management System) 📦

Um microsserviço desenvolvido em **Java** e **Spring Boot** responsável por consumir eventos de pedidos via mensageria, persisti-los em um banco de dados NoSQL e expor uma API REST com recursos de paginação e agregações financeiras.

## 🛠️ Tecnologias Utilizadas

* **Java 17+**
* **Spring Boot 3** (Web, Data MongoDB, AMQP)
* **RabbitMQ** (Message Broker)
* **MongoDB** (NoSQL Database)
* **Docker & Docker Compose** (Infraestrutura)
* **Maven** (Gerenciamento de dependências)

## ⚙️ Arquitetura e Fluxo de Dados

1.  **Consumo de Mensagens:** A aplicação escuta uma fila no RabbitMQ aguardando novos eventos de pedidos (`OrderCreatedEvent`).
2.  **Persistência:** Assim que consumido, o pedido é mapeado e salvo no MongoDB (`tb_orders`).
3.  **Disponibilização de Dados:** Uma API REST permite consultar os pedidos de um cliente específico com paginação, além de realizar uma **Aggregation** diretamente no MongoDB para calcular o valor total gasto pelo cliente.

## 🚀 Como Executar o Projeto

### Pré-requisitos
Certifique-se de ter o **Docker Desktop** e o **Java/Maven** instalados na sua máquina.

### Passo a Passo

1.  **Clone o repositório:**
    ```bash
    git clone [https://github.com/Lucass-Alvess/OrderMS)
    cd orderms
    ```

2.  **Suba a infraestrutura (RabbitMQ e MongoDB):**
    Na raiz do projeto, execute o comando abaixo para iniciar os containers:
    ```bash
    docker-compose up -d
    ```
    *Dica: Você pode acessar o painel do RabbitMQ em `http://localhost:15672` (Usuário: `guest` / Senha: `guest`).*

3.  **Inicie a aplicação Spring Boot:**
    Pela sua IDE de preferência (IntelliJ, Eclipse) ou via terminal:
    ```bash
    ./mvnw spring-boot:run
    ```

## 📡 Endpoints da API

### `GET /customers/{customerId}/orders`
Lista os pedidos de um cliente com paginação e retorna o somatório total gasto.

**Parâmetros (Query Params):**
* `page` (opcional, padrão: 0): Número da página.
* `pageSize` (opcional, padrão: 10): Quantidade de itens por página.

**Exemplo de Requisição:**
`GET http://localhost:8080/customers/1/orders?page=0&pageSize=10`

**Exemplo de Resposta de Sucesso (200 OK):**
```json
{
    "summary": {
        "totalOnOrders": 120.00
    },
    "data": [
        {
            "orderId": 1001,
            "customerId": 1,
            "total": 120.00
        }
    ],
    "pagination": {
        "pages": 0,
        "pageSize": 10,
        "totalElements": 1,
        "totalPages": 1
    }
}
