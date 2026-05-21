# checkin-service

Reactive microservice for managing user check-ins and check-outs in smart environments using Spring WebFlux, MongoDB, and Apache Kafka.

---

# Overview

The `checkin-service` is responsible for:

- registering user check-ins and check-outs in environments such as gyms, coworking spaces, and events
- storing reactive historical data in MongoDB
- exposing real-time occupancy information
- publishing Kafka events for downstream consumers
- supporting observability and cloud-native deployment
- being ready for Kubernetes and future AI-driven integrations

---

# Main Technologies

- Java 21
- Spring Boot 3
- Spring WebFlux
- Reactive MongoDB
- Apache Kafka
- Docker
- Docker Compose
- Gradle Groovy DSL
- Spring Actuator
- Prometheus

---

# Architecture

This service follows a reactive and event-driven microservice architecture.

Main characteristics:

- non-blocking APIs using WebFlux
- reactive MongoDB persistence
- Kafka asynchronous event publishing
- scalable cloud-native design
- ready for observability and distributed tracing
- container-first approach using Docker

---

# Package Structure

```text
src/main/java/...

config       -> Kafka, MongoDB, WebFlux and observability configuration
controller   -> reactive REST endpoints
service      -> business rules and reactive orchestration
repository   -> reactive MongoDB repositories
dto          -> HTTP contracts and Kafka events
document     -> MongoDB document models
kafka        -> Kafka producers and topic integration
mapper       -> DTO and document conversion layer
exception    -> global exception handling
health       -> reactive health indicators
util         -> utility classes and tracing helpers
```

---

# REST Endpoints

## Create Check-in

```http
POST /api/checkins
```

Creates a new check-in.

---

## Create Checkout

```http
POST /api/checkins/checkout
```

Creates a checkout for an existing check-in.

---

## Find User Check-ins

```http
GET /api/checkins/user/{userId}
```

Returns all check-ins for a specific user.

---

## Get Current Occupancy

```http
GET /api/checkins/occupancy/{location}
```

Returns the current occupancy of a location.

---

## Get Location History

```http
GET /api/checkins/history/{location}
```

Returns the historical check-in data for a location.

---

# Example JSON Payloads

## Create Check-in

```json
{
  "userId": "user-123",
  "location": "academy-north",
  "metadata": {
    "membershipLevel": "premium"
  }
}
```

---

## Create Checkout

```json
{
  "checkinId": "6451f6acb12345d67e8ef012"
}
```

---

# Example Kafka Event

```json
{
  "eventType": "CHECKIN_CREATED",
  "timestamp": "2026-05-16T12:00:00Z",
  "traceId": "abc123-trace",
  "payload": {
    "checkinId": "6451f6acb12345d67e8ef012",
    "userId": "user-123",
    "location": "academy-north",
    "checkinTime": "2026-05-16T12:00:00Z",
    "status": "CHECKED_IN"
  }
}
```

---

# Example API Response

```json
{
  "id": "6451f6acb12345d67e8ef012",
  "userId": "user-123",
  "location": "academy-north",
  "checkinTime": "2026-05-16T12:00:00Z",
  "checkoutTime": null,
  "status": "CHECKED_IN",
  "metadata": {
    "membershipLevel": "premium"
  },
  "createdAt": "2026-05-16T12:00:00Z"
}
```

---

# Observability

The service includes observability support through Spring Actuator and Prometheus integration.

Available endpoints:

```text
/actuator/health
/actuator/info
/actuator/prometheus
```

Features:

- structured logging
- ISO8601 timestamps
- Prometheus metrics support
- Grafana integration ready
- reactive health checks

---

# Running Locally

## Requirements

- Java 21
- Docker
- Docker Compose

---

## Start Infrastructure

```bash
docker compose up -d
```

This starts:

- MongoDB
- Apache Kafka
- Zookeeper

---

## Run Application

```bash
./gradlew bootRun
```

---

# Environment Variables

Example configuration:

```env
MONGO_URI=mongodb://localhost:27017/checkin_db
KAFKA_BOOTSTRAP_SERVERS=localhost:9092
```

---

# Docker Support

The application includes Docker support and can be containerized easily.

Build image:

```bash
docker build -t checkin-service .
```

Run container:

```bash
docker run -p 8080:8080 checkin-service
```

---

# Kubernetes Ready

Recommended Kubernetes setup:

- Deployment
- HorizontalPodAutoscaler
- ConfigMap
- Secret
- Prometheus Operator
- Ingress Controller

Recommended probes:

```text
/actuator/health/liveness
/actuator/health/readiness
```

---

# AWS Suggestions

Recommended AWS architecture:

- Amazon EKS
- Amazon MSK
- MongoDB Atlas or Amazon DocumentDB
- CloudWatch
- Prometheus
- Grafana

Possible future integrations:

- AWS Lambda consumers
- API Gateway
- EventBridge
- OpenSearch

---

# Scalability and Future Evolution

Possible future improvements:

- CQRS architecture
- Event Sourcing
- Kafka Streams
- AI-driven occupancy prediction
- Real-time analytics
- Distributed tracing
- Multi-tenant support
- Dedicated reporting microservices

---

# Future AI Integrations

The architecture was designed to support future AI features such as:

- occupancy prediction
- anomaly detection
- user behavior analysis
- intelligent recommendation systems
- smart capacity management

---

# Development Goals

This project was created to explore:

- reactive programming
- event-driven architecture
- scalable backend systems
- cloud-native applications
- distributed systems
- observability patterns
- modern Java backend engineering

---

# Author

Developed by Ugo Gemesio.

Backend Engineer focused on:
- Java
- Spring Boot
- Reactive Systems
- Kafka
- Cloud-Native Architecture
- Distributed Systems
