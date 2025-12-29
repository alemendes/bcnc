# Servicio de Precios

Microservicio desarrollado en Spring Boot para consulta de precios por fecha,
producto y cadena, según prueba técnica.

## Tecnologías
- Java 17
- Spring Boot 3.5.9
- Maven
- PostgreSQL 15
- Lombok
- Docker y Docker Compose
- pgAdmin 4

## Arquitectura
- Arquitectura Hexagonal
- DDD (Domain-Driven Design)
- SOLID
- API REST
- Contenedores con Docker

## Endpoint

### Consulta de Precios
```
GET /prices?brandId={brandId}&productId={productId}&date={date}
```

#### Parámetros:
- `brandId` (obligatorio): ID de la marca/cadena
- `productId` (obligatorio): ID del producto
- `date` (obligatorio): Fecha de consulta (formato ISO-8601)

#### Ejemplo de Uso:
```bash
curl "http://localhost:8080/prices?brandId=1&productId=35455&date=2020-06-14T10:00:00"
```

## Requisitos Previos
- Docker 20.10+ y Docker Compose 2.0+
- Maven 3.8+ (solo para desarrollo local)
- Java 17 (solo para desarrollo local)

## Ejecución con Docker Compose

El proyecto utiliza Docker Compose para gestionar todos los servicios necesarios:
- Aplicación Spring Boot
- PostgreSQL 15
- pgAdmin 4 (interfaz web para la gestión de la base de datos)

### Iniciar la aplicación
```bash
docker-compose up --build
```

### Acceso a los servicios
- **Aplicación**: http://localhost:8080
- **pgAdmin**: http://localhost:5050
  - Email: admin@example.com
  - Contraseña: admin
  - Para conectarse a la base de datos en pgAdmin:
    - Host: db
    - Puerto: 5432
    - Base de datos: pricingdb
    - Usuario: postgres
    - Contraseña: postgres

### Detener la aplicación
```bash
docker-compose down
```

## Desarrollo Local

### Configuración de la Base de Datos
La base de datos PostgreSQL puede ser accedida localmente en el puerto 5432:
- Host: localhost
- Base de datos: pricingdb
- Usuario: postgres
- Contraseña: postgres

### Ejecutar sin Docker
```bash
mvn spring-boot:run
```

## Estructura del Proyecto
```
src/
├── main/
│   ├── java/
│   │   └── es/bcnc/commercial/pricing/
│   │       ├── application/     # Casos de uso y servicios
│   │       ├── domain/          # Lógica de dominio y entidades
│   │       └── infrastructure/  # Controladores, repositorios y configuraciones
│   └── resources/
│       ├── schema.sql          # Script de creación de la base de datos
│       └── data.sql            # Datos iniciales
└── test/                       # Pruebas unitarias y de integración
```

## Pruebas
- Pruebas de integración cubriendo los 5 escenarios del enunciado
- Cobertura mínima requerida: 80% (JaCoCo)

Para ejecutar las pruebas:
```bash
mvn clean verify
```

## Variables de Entorno

Se pueden configurar las siguientes variables de entorno:

- `SPRING_DATASOURCE_URL`: URL de conexión a la base de datos (por defecto: `jdbc:postgresql://localhost:5432/pricingdb`)
- `SPRING_DATASOURCE_USERNAME`: Usuario de la base de datos (por defecto: `postgres`)
- `SPRING_DATASOURCE_PASSWORD`: Contraseña de la base de datos (por defecto: `postgres`)
- `SPRING_JPA_HIBERNATE_DDL_AUTO`: Comportamiento de Hibernate (por defecto: `update`)
