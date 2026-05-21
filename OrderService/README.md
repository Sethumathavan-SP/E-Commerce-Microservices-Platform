# Order Service Application

A Spring Boot microservice for managing orders in an online shopping system.

## Prerequisites

- Java 21 or higher
- Maven 3.6+
- Docker (for MySQL)
- MySQL 8.3 (running in Docker on port 3307)

## Quick Start

### 1. Start MySQL Database

```bash
docker-compose up -d
```

This will start MySQL on port 3307 with:
- Username: `root`
- Password: `1234`
- Database: `orders` (auto-created)

### 2. Build the Application

```bash
mvn clean package -DskipTests
```

### 3. Run the Application

**Option A: Using Maven**
```bash
mvn spring-boot:run
```

**Option B: Using Java**
```bash
java -jar target/OrderService-0.0.1-SNAPSHOT.jar
```

The application will start on **port 8081**.

## API Endpoints

### Create Order

**Endpoint:** `POST /api/orders`

**Request Body:**
```json
{
  "skuCode": "PRODUCT-123",
  "price": 99.99,
  "quantity": 2
}
```

**Example using curl:**
```bash
curl -X POST http://localhost:8081/api/orders \
  -H "Content-Type: application/json" \
  -d '{"skuCode":"PRODUCT-123","price":99.99,"quantity":2}'
```

**Example using PowerShell:**
```powershell
Invoke-RestMethod -Uri "http://localhost:8081/api/orders" -Method POST -ContentType "application/json" -Body '{"skuCode":"PRODUCT-123","price":99.99,"quantity":2}'
```

**Response:** `201 Created` (if successful)

## Database Schema

The application uses Flyway for database migrations. The schema is automatically created on startup.

**Table: orders**
```sql
CREATE TABLE orders (
    ID INTEGER(20) NOT NULL AUTO_INCREMENT,
    order_number varchar(255) NOT NULL,
    sku_Code varchar(255) NOT NULL,
    price decimal(19,2) NOT NULL,
    quantity int(11),
    primary key (ID)
);
```

## Configuration

Configuration is in `src/main/resources/application.properties`:

```properties
# Application
spring.application.name=OrderService
server.port=8081

# Database
spring.datasource.url=jdbc:mysql://localhost:3307/orders?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=1234
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA/Hibernate
spring.jpa.hibernate.ddl-auto=none
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect

# Flyway
spring.flyway.enabled=true
spring.flyway.baseline-on-migrate=true
spring.flyway.locations=classpath:db/migration
```

## Testing

### Test the API

Run the included test script:
```bash
test-api.bat
```

Or manually test with curl:
```bash
curl -X POST http://localhost:8081/api/orders ^
  -H "Content-Type: application/json" ^
  -d "{\"skuCode\":\"TEST-001\",\"price\":29.99,\"quantity\":5}"
```

### Verify Data in Database

```bash
docker exec -it mysql mysql -uroot -p1234 -e "USE orders; SELECT * FROM orders;"
```

## Troubleshooting

### Port 8081 Already in Use

If you see: `Port 8081 was already in use`

**Solution:** Stop the existing process or change the port in `application.properties`

Find process using port 8081:
```bash
netstat -ano | findstr "8081"
```

Kill the process (replace PID):
```bash
taskkill /PID <PID> /F
```

### Database Connection Failed

If you see: `Communications link failure`

**Solution:** Ensure MySQL container is running
```bash
docker ps
docker-compose up -d  # If not running
```

### Table 'orders' doesn't exist

**Solution:** The application should auto-create the table via Flyway. If not:

1. Ensure Flyway is enabled in `application.properties`
2. Check migration file exists: `src/main/resources/db/migration/V1__init.sql`
3. Manually create the table:
```bash
docker exec -it mysql mysql -uroot -p1234 -e "CREATE DATABASE IF NOT EXISTS orders; USE orders; CREATE TABLE orders (ID INTEGER(20) NOT NULL AUTO_INCREMENT, order_number varchar(255) NOT NULL, sku_Code varchar(255) NOT NULL, price decimal(19,2) NOT NULL, quantity int(11), primary key (ID));"
```

### Lombok Errors

If you see: `cannot find symbol: method setXxx()`

**Solution:** Ensure Lombok is installed in your IDE
- IntelliJ IDEA: Install Lombok plugin and enable annotation processing
- Eclipse: Install Lombok via `java -jar lombok.jar`

## Project Structure

```
OrderService/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/onlineShopping/OrderService/
│   │   │       ├── OrderServiceApplication.java
│   │   │       ├── controller/
│   │   │       │   └── Order.java
│   │   │       ├── DTO/
│   │   │       │   └── OrderRequest.java
│   │   │       ├── models/
│   │   │       │   └── Order.java
│   │   │       ├── repository/
│   │   │       │   └── OrdersRepository.java
│   │   │       └── Service/
│   │   │           └── OrderRequestService.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── db/
│   │           └── migration/
│   │               └── V1__init.sql
│   └── test/
├── docker-compose.yml
├── pom.xml
├── test-api.bat
├── FIXES_SUMMARY.md
└── README.md
```

## Technologies Used

- **Spring Boot 4.0.3** - Application framework
- **Spring Data JPA** - Database access
- **Hibernate 7.2.4** - ORM
- **MySQL 8.3** - Database
- **Flyway 10.4.1** - Database migrations
- **Lombok 1.18.34** - Reduce boilerplate code
- **Maven** - Build tool

## License

This is a demo project for educational purposes.

## Support

For issues, please check `FIXES_SUMMARY.md` for common problems and solutions.

