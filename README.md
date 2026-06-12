# E-Commerce Marketplace Backend

Enterprise-grade Spring Boot microservices architecture for an e-commerce marketplace.

## Features
- API Gateway with routing, JWT validation, CORS
- Discovery Service (Eureka)
- Config Server
- Identity Service with registration and login
- User, Product, Search, Cart, Wishlist, Order, Payment, Coupon, Review, Notification, Seller, Admin, Analytics services
- MySQL, Redis, Kafka, Elasticsearch, Prometheus, Grafana, Zipkin
- Docker Compose and Kubernetes manifests
- GitHub Actions CI/CD

## Getting Started

1. Install Docker and Docker Compose.
2. Run `docker compose up --build`.
3. Access services:
   - API Gateway: http://localhost:8080
   - Eureka: http://localhost:8761
   - Config Server: http://localhost:8888
   - Prometheus: http://localhost:9090
   - Grafana: http://localhost:3000

## Database
The `database/flyway/V1__initial_schema.sql` file contains the full schema for the marketplace.

## Notes
- The root `Dockerfile` builds each service via build arg `SERVICE`.
- Services are configured to register with Eureka and expose actuator metrics.
