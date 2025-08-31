# WebFlux Reactive API with Real-Time Monitoring

## 🛠 Technologies & Tools

![Python](https://img.shields.io/badge/-Python-3776AB?style=flat-square&logo=python&logoColor=white)
![Django](https://img.shields.io/badge/-Django-092E20?style=flat-square&logo=django&logoColor=white)
![Docker](https://img.shields.io/badge/-Docker-2496ED?style=flat-square&logo=docker&logoColor=white)
![Redis](https://img.shields.io/badge/-Redis-DC382D?style=flat-square&logo=redis&logoColor=white)
![Pytest](https://img.shields.io/badge/-Pytest-0A9EDC?style=flat-square&logo=pytest&logoColor=white)

A reactive REST API built with Spring WebFlux, MongoDB, and a complete monitoring stack with Prometheus + Grafana for real-time observability.

## 🚀 Technologies Used

### Core Application

- **Spring Boot 3.2.0**
- **Spring WebFlux** - Reactive programming
- **MongoDB Reactive** - Reactive NoSQL database
- **Spring Validation** - Data validation
- **Spring Boot Actuator** - Metrics and monitoring
- **Java 17**
- **Maven**

### Monitoring and Observability

- **Prometheus** - Metrics collection
- **Grafana** - Real-time graphic dashboard
- **Micrometer** - Application metrics
- **Docker & Docker Compose** - Service orchestration

## 📋 Features

### Reactive API

- ✅ Fully reactive REST API with Spring WebFlux
- ✅ CRUD operations for products
- ✅ Data validation with Bean Validation
- ✅ Global exception handling
- ✅ Search by category and name
- ✅ Filtering by active/inactive products

### Database

- ✅ Reactive MongoDB with Spring Data
- ✅ Non-blocking asynchronous operations
- ✅ Docker container for development

### Real-Time Monitoring

- ✅ **Prometheus** - Metrics collection
- ✅ **Grafana** - Interactive graphical dashboard
- ✅ HTTP, JVM, and MongoDB metrics
- ✅ Alerts and notifications
- ✅ Complete stack with Docker Compose

### Observability

- ✅ Automatic health checks
- ✅ Performance metrics
- ✅ Request traceability
- ✅ System resource monitoring

## 🏗️ System Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                    MONITORING STACK                         │
├─────────────────────────────────────────────────────────────┤
│  Grafana (3000)  │  Prometheus (9090)  │  MongoDB (27017)  │
│  - Dashboard     │  - Metrics          │  - Database       │
│  - Alerts        │  - Targets          │  - Reactive       │
└─────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────┐
│              SPRING WEBFLUX API (8080)                     │
├─────────────────────────────────────────────────────────────┤
│  /api/products    │  /actuator/*    │  /api/demo/*       │
│  - Reactive CRUD  │  - Health       │  - Test Endpoints  │
│  - Validation     │  - Prometheus   │  - No MongoDB      │
└─────────────────────────────────────────────────────────────┘
```

### Code Structure

```
src/
├── main/
│   ├── java/com/example/webfluxapi/
│   │   ├── controller/        # REST Controllers
│   │   │   ├── ProductController.java    # Products API
│   │   │   └── DemoController.java       # Demo endpoints
│   │   ├── model/            # Data entities
│   │   │   └── Product.java             # Product model
│   │   ├── repository/       # Reactive repositories
│   │   │   └── ProductRepository.java   # MongoDB reactive
│   │   ├── service/          # Business logic
│   │   │   └── ProductService.java      # Product services
│   │   ├── config/           # Configuration
│   │   │   └── MetricsConfig.java       # Custom metrics
│   │   ├── exception/        # Exception handling
│   │   └── WebfluxApiApplication.java
│   └── resources/
│       └── application.yml   # Complete configuration
├── monitoring/               # Monitoring stack
│   ├── prometheus.yml       # Prometheus configuration
│   └── grafana/            # Grafana configuration
│       ├── provisioning/
│       │   ├── datasources/ # Data sources
│       │   └── dashboards/  # Automatic dashboards
│       └── dashboards/     # Dashboard files
├── docker-compose.yml      # Complete orchestration
└── test/                   # Unit tests
```

## 🐳 Quick Start

### 1. Prerequisites

- Java 17+
- Maven 3.6+
- Docker & Docker Compose

### 2. Launch Complete Stack

```bash
# Clone the repository
git clone <repository-url>
cd webflux

# Start the entire monitoring stack
docker-compose up -d

# Compile and run the application
mvn spring-boot:run
```

### 3. Verify Services

```bash
# WebFlux API
curl http://localhost:8080/actuator/health

# Prometheus
curl http://localhost:9090/-/healthy

# Grafana (browser)
open http://localhost:3000
```

## 🌐 Access URLs

| Service         | URL                       | Credentials | Description         |
| --------------- | ------------------------- | ----------- | ------------------- |
| **WebFlux API** | http://localhost:8080     | -           | Main REST API       |
| **Grafana**     | http://localhost:3000     | admin/admin | Graphical dashboard |
| **Prometheus**  | http://localhost:9090     | -           | Metrics and targets |
| **MongoDB**     | mongodb://localhost:27017 | -           | Database            |
| **Health**      | :8080/actuator/health     | -           | Application status  |
| **Metrics**     | :8080/actuator/prometheus | -           | Metrics endpoint    |

## 📡 API Endpoints

### Products

| Method   | Endpoint                             | Description               |
| -------- | ------------------------------------ | ------------------------- |
| `GET`    | `/api/products`                      | Get all products          |
| `GET`    | `/api/products?category=electronics` | Filter by category        |
| `GET`    | `/api/products?search=phone`         | Search by name            |
| `GET`    | `/api/products?includeInactive=true` | Include inactive products |
| `GET`    | `/api/products/{id}`                 | Get product by ID         |
| `POST`   | `/api/products`                      | Create new product        |
| `PUT`    | `/api/products/{id}`                 | Update product            |
| `DELETE` | `/api/products/{id}`                 | Delete product            |
| `PATCH`  | `/api/products/{id}/deactivate`      | Deactivate product        |

### Monitoring and Observability

| Method | Endpoint               | Description                  |
| ------ | ---------------------- | ---------------------------- |
| `GET`  | `/actuator/health`     | Application status           |
| `GET`  | `/actuator/info`       | Application information      |
| `GET`  | `/actuator/metrics`    | Available metrics            |
| `GET`  | `/actuator/prometheus` | Metrics in Prometheus format |

# Reactive REST API with Spring WebFlux and MongoDB

This project is a reactive REST API for product management, built with Spring Boot WebFlux and MongoDB. It includes monitoring with Prometheus and Grafana.

## Features

- Reactive REST API using Spring WebFlux
- Data persistence with MongoDB (reactive)
- Monitoring with Prometheus and Grafana
- Global exception handling
- Basic unit tests

## Project Structure

```
docker-compose.yml
pom.xml
src/
  main/
    java/com/example/webfluxapi/
      config/
      controller/
      exception/
      model/
      repository/
      service/
    resources/
      application.yml
      application-dev.yml
  test/
    java/com/example/webfluxapi/
README.md
monitoring/
  prometheus.yml
  grafana/
    dashboards/
    provisioning/
```

## Prerequisites

- Java 17+
- Maven
- Docker and Docker Compose

## Setup and Run

### 1. Clone the repository

```bash
git clone <repository-url>
cd webflux
```

### 2. Start MongoDB, Prometheus, and Grafana

```bash
docker-compose up -d
```

### 3. Build and run the application

```bash
mvn clean compile
mvn spring-boot:run -Dspring.profiles.active=dev
```

### 4. Access the API

- Test endpoint: [http://localhost:8080/api/demo/hello](http://localhost:8080/api/demo/hello)
- Product CRUD: [http://localhost:8080/api/products](http://localhost:8080/api/products)

### 5. Monitoring

- Prometheus: [http://localhost:9090](http://localhost:9090)
- Grafana: [http://localhost:3000](http://localhost:3000) (default user/password: admin/admin)

## Main Endpoints

| Method | Endpoint           | Description       |
| ------ | ------------------ | ----------------- |
| GET    | /api/products      | List products     |
| GET    | /api/products/{id} | Get product by ID |
| POST   | /api/products      | Create product    |
| PUT    | /api/products/{id} | Update product    |
| DELETE | /api/products/{id} | Delete product    |

## Tests

```bash
mvn test
```

## Notes

- The `dev` profile uses the `application-dev.yml` configuration.
- Monitoring is available only if Prometheus and Grafana are running.

## Author

- kuztaf

````

### Troubleshooting

```bash
# Check MongoDB connectivity
curl http://localhost:8080/actuator/health

# Check targets in Prometheus
curl http://localhost:9090/api/v1/targets

# Check available metrics
curl http://localhost:8080/actuator/metrics

# Spring Boot application logs
tail -f logs/spring.log
````

## 🧪 Testing and Validation

### Unit Tests

```bash
# Run all tests
mvn test

# Run with coverage
mvn test jacoco:report

# Run specific tests
mvn test -Dtest=ProductControllerTest
```

### Integration Tests

```bash
# Verify complete stack
./scripts/health-check.sh

# Load tests
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d @test-data/sample-product.json
```

## 📊 Monitoring Stack

### Prometheus (http://localhost:9090)

**Target Configuration:**

```yaml
# monitoring/prometheus.yml
scrape_configs:
  - job_name: "webflux-api"
    metrics_path: "/actuator/prometheus"
    static_configs:
      - targets: ["host.docker.internal:8080"]
```

**Main Metrics:**

- `http_server_requests_seconds_count` - HTTP request counters
- `jvm_memory_used_bytes` - JVM memory usage
- `mongodb_driver_pool_*` - MongoDB metrics
- `products_created_total` - Products created (custom metric)
- `products_search_total` - Searches performed (custom metric)

### Grafana (http://localhost:3000)

**Default credentials:** `admin/admin`

**Included Dashboards:**

- **Spring Boot Metrics** - General application metrics
- **HTTP Requests** - Analysis of requests and responses
- **JVM Performance** - Memory, GC, threads
- **MongoDB Metrics** - Database operations

**Preconfigured Data Sources:**

- Prometheus (http://prometheus:9090)

### MongoDB (mongodb://localhost:27017)

**Database:** `webflux_products`
**Collections:** `products`

**Reactive Configuration:**

- Connection Pool: 100 maximum connections
- Timeout: 30 seconds
- Auto-reconnection enabled

## 🔧 Detailed Configuration

### application.yml

```yaml
server:
  port: 8080

app:
  mongodb:
    enabled: true

spring:
  data:
    mongodb:
      uri: mongodb://localhost:27017/webflux_products
      auto-index-creation: true
  application:
    name: webflux-api

management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics,prometheus
  endpoint:
    prometheus:
      enabled: true
  prometheus:
    metrics:
      export:
        enabled: true
```

### Docker Compose Stack

```yaml
# docker-compose.yml
services:
  mongodb:
    image: mongo:latest
    ports: ["27017:27017"]

  prometheus:
    image: prom/prometheus:latest
    ports: ["9090:9090"]

  grafana:
    image: grafana/grafana:latest
    ports: ["3000:3000"]
    environment:
      - GF_SECURITY_ADMIN_PASSWORD=admin
```

## 📄 License

This project is under the MIT License - see the [LICENSE.md](LICENSE.md) file for details.

---

## 🎉 Project Status

**✅ FULLY FUNCTIONAL**

- **Reactive API**: CRUD operations with Spring WebFlux
- **Database**: Reactive MongoDB with Docker
- **Monitoring**: Prometheus + Grafana real-time dashboard
- **Observability**: Metrics, health checks, and complete traceability
- **Complete Stack**: Docker Compose orchestrating all services

### 📊 Verified Metrics

- HTTP requests: ✅ Working
- JVM memory: ✅ Working
- MongoDB operations: ✅ Working
- Custom metrics: ✅ Working
- Grafana dashboards: ✅ Working

### 🌐 Active Services

- **WebFlux API**: http://localhost:8080 ✅
- **Grafana**: http://localhost:3000 (admin/admin) ✅
- **Prometheus**: http://localhost:9090 ✅
- **MongoDB**: mongodb://localhost:27017 ✅

**Ready to use in development and production!** 🚀

## 📈 Available Metrics and Alerts

### Application Metrics

- **HTTP Requests**: Latency, throughput, status codes
- **JVM Memory**: Heap, non-heap, garbage collection
- **MongoDB**: Connections, operations, latency
- **Custom Metrics**: Products created, searches

### Suggested Alerts

- Response time > 500ms
- Error rate > 5%
- Memory usage > 80%
- MongoDB connection failures

### Grafana Dashboards

1. **Application Overview** - System overview
2. **HTTP Performance** - HTTP request analysis
3. **JVM Monitoring** - JVM performance
4. **Database Metrics** - MongoDB operations

## 🚀 Advanced Features Implemented

### Reactive Programming

- ✅ **Mono & Flux** - Non-blocking reactive streams
- ✅ **Backpressure** - Automatic flow control
- ✅ **Error Handling** - Reactive exception handling
- ✅ **Composition** - Advanced reactive operators

### Complete Observability

- ✅ **Distributed Tracing** - Request traceability
- ✅ **Custom Metrics** - Specific business metrics
- ✅ **Health Indicators** - Custom health checks
- ✅ **Real-time Monitoring** - Live dashboard

### Reactive Database

- ✅ **Reactive Repositories** - Non-blocking operations
- ✅ **Conditional Loading** - Conditional component loading
- ✅ **Connection Pooling** - Optimized connection pool
- ✅ **Index Management** - Automatic index creation

## 🎯 Upcoming Features

### Planned Functionality

- [ ] **JWT Authentication** - Token-based security
- [ ] **Rate Limiting** - Request speed control
- [ ] **Redis Caching** - Reactive distributed cache
- [ ] **WebSockets** - Real-time communication
- [ ] **Event Sourcing** - Event-driven architecture

### Monitoring Improvements

- [ ] **Custom Dashboards** - Domain-specific dashboards
- [ ] **Alerting Rules** - Automatic alert rules
- [ ] **Log Aggregation** - Log centralization with ELK
- [ ] **APM Integration** - Application Performance Monitoring

### DevOps and Deployment

- [ ] **Kubernetes Deployment** - Orchestration with K8s
- [ ] **CI/CD Pipeline** - GitHub Actions
- [ ] **Multi-environment** - Development/production profiles
- [ ] **Infrastructure as Code** - Terraform/Helm charts
