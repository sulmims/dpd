```mermaid
graph TD
    subgraph "Client"
        A[External System / Postman]
    end

    subgraph "Spring Boot Application (orders-app)"
        B(OrderController <br> /orders REST API)
        C{Kafka Producer}

        subgraph "Consumers"
            G[DbLogger Consumer]
            H[EmailWorker Consumer]
        end

        subgraph "Resilience"
            I(RateLimiter & Bulkhead)
        end

        J[MockEmailClient]
    end

    subgraph "Kafka"
        D[orders.raw topic]
        E[orders.toEmail topic]
        F[orders.dlt topic]
    end

    subgraph "Database"
        K[(PostgreSQL)]
    end

    A -- HTTP POST --> B
    B -- Publishes Event --> C
    C -- "key: shipmentNumber" --> D
    C -- "key: shipmentNumber" --> E
    B -- "202 Accepted" --> A

    D -- Consumes --> G
    G -- Persists Event --> K

    E -- Consumes --> H
    H -- Applies --> I
    I -- Permits --> J
    I -- Rejects / Fails --> F
```
