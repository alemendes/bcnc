# Prices Service

Microsserviço desenvolvido em Spring Boot para consulta de preços por data,
produto e cadeia, conforme prova técnica.

## Tecnologias
- Java 17
- Spring Boot 3.5.9
- Maven
- PostgreSQL 15
- Lombok
- Docker e Docker Compose
- pgAdmin 4

## Arquitetura
- Arquitetura Hexagonal
- DDD (Domain-Driven Design)
- SOLID
- API REST
- Containerização com Docker

## Endpoint

### Consulta de Preços
```
GET /prices?brandId={brandId}&productId={productId}&date={date}
```

#### Parâmetros:
- `brandId` (obrigatório): ID da marca/cadeia
- `productId` (obrigatório): ID do produto
- `date` (obrigatório): Data da consulta (formato ISO-8601)

#### Exemplo de Uso:
```bash
curl "http://localhost:8080/prices?brandId=1&productId=35455&date=2020-06-14T10:00:00"
```

## Pré-requisitos
- Docker 20.10+ e Docker Compose 2.0+
- Maven 3.8+ (apenas para desenvolvimento local)
- Java 17 (apenas para desenvolvimento local)

## Execução com Docker Compose

O projeto utiliza Docker Compose para gerenciar todos os serviços necessários:
- Aplicação Spring Boot
- PostgreSQL 15
- pgAdmin 4 (interface web para gerenciamento do banco de dados)

### Iniciar a aplicação
```bash
docker-compose up --build
```

### Acessar os serviços
- **Aplicação**: http://localhost:8080
- **pgAdmin**: http://localhost:5050
  - Email: admin@example.com
  - Senha: admin
  - Para conectar ao banco de dados no pgAdmin:
    - Host: db
    - Port: 5432
    - Database: pricingdb
    - Username: postgres
    - Password: postgres

### Parar a aplicação
```bash
docker-compose down
```

## Desenvolvimento Local

### Configuração do Banco de Dados
O banco de dados PostgreSQL pode ser acessado localmente na porta 5432:
- Host: localhost
- Database: pricingdb
- Username: postgres
- Password: postgres

### Executando sem Docker
```bash
mvn spring-boot:run
```

## Estrutura do Projeto
```
src/
├── main/
│   ├── java/
│   │   └── es/bcnc/commercial/pricing/
│   │       ├── application/     # Casos de uso e serviços
│   │       ├── domain/          # Lógica de domínio e entidades
│   │       └── infrastructure/  # Controladores, repositórios e configurações
│   └── resources/
│       ├── schema.sql          # Script de criação do banco de dados
│       └── data.sql            # Dados iniciais
└── test/                       # Testes unitários e de integração
```

## Testes
- Testes de integração cobrindo os 5 cenários do enunciado
- Cobertura mínima exigida: 80% (JaCoCo)

Para executar os testes:
```bash
mvn clean verify
```

## Variáveis de Ambiente

As seguintes variáveis de ambiente podem ser configuradas:

- `SPRING_DATASOURCE_URL`: URL de conexão com o banco de dados (padrão: `jdbc:postgresql://localhost:5432/pricingdb`)
- `SPRING_DATASOURCE_USERNAME`: Usuário do banco de dados (padrão: `postgres`)
- `SPRING_DATASOURCE_PASSWORD`: Senha do banco de dados (padrão: `postgres`)
- `SPRING_JPA_HIBERNATE_DDL_AUTO`: Comportamento do Hibernate (padrão: `update`)
