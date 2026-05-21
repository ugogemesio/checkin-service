# checkin-service

Microservice reativo para registro de check-ins/check-outs em ambientes inteligentes com Kafka e MongoDB.

## Visão Geral

O `checkin-service` é responsável por:
- registrar check-ins e check-outs de usuários em ambientes como academias, coworkings e eventos
- armazenar histórico reativo em MongoDB
- expor dados de ocupação em tempo real
- publicar eventos Kafka para consumidores downstream
- ser pronto para Kubernetes, observabilidade e expansão futura via IA

## Tecnologias Principais

- Java 21
- Spring Boot 3
- Spring WebFlux
- Reactive MongoDB
- Apache Kafka
- Docker / Docker Compose
- Gradle Groovy DSL
- Actuator + Prometheus

## Estrutura de Pacotes

- `config` - configuração de Kafka, Mongo, WebFlux e observabilidade
- `controller` - endpoints REST reativos
- `service` - regras de negócio e orquestração reativa
- `repository` - persistência Mongo reativa
- `dto` - contratos HTTP e eventos Kafka
- `document` - modelos MongoDB
- `kafka` - produtor e tópicos
- `mapper` - conversão entre documentos e DTOs
- `exception` - tratamento global e exceções de domínio
- `health` - indicadores e saúde reativa

## Endpoints REST

1. `POST /api/checkins`
   - cria check-in
2. `POST /api/checkins/checkout`
   - regista checkout
3. `GET /api/checkins/user/{userId}`
   - retorna check-ins de um usuário
4. `GET /api/checkins/occupancy/{location}`
   - retorna ocupação atual de uma unidade
5. `GET /api/checkins/history/{location}`
   - retorna histórico de check-ins para uma unidade

## Exemplos de Payload JSON

Criar check-in:
```json
{
  "userId": "user-123",
  "location": "academy-north",
  "metadata": {
    "membershipLevel": "premium"
  }
}
```

Criar checkout:
```json
{
  "checkinId": "6451f6acb12345d67e8ef012"
}
```

## Exemplo de Evento Kafka

```json
{
  "eventType": "CHECKIN_CREATED",
  "timestamp": "2026-05-16T12:00:00Z",
  "traceId": "abc123-trace",
  "payload": {
    "checkinId": "6451f6acb12345d67e8ef012",
    "userId": "user-123",
    "location": "academy-north",
    "checkinTime": "2026-05-16T12:00:00Z"
  }
}
```

## Respostas de Exemplo

```json
{
  "id": "6451f6acb12345d67e8ef012",
  "userId": "user-123",
  "location": "academy-north",
  "checkinTime": "2026-05-16T12:00:00Z",
  "status": "CHECKED_IN"
}
```

## Observabilidade

- Actuator endpoints: `/actuator/health`, `/actuator/info`, `/actuator/prometheus`
- Logs estruturados via Log4j2 e padrão `ISO8601`
- Pronto para Prometheus/Grafana

## Kubernetes Ready

### Recomendações
- use `Deployment` e `HorizontalPodAutoscaler`
- configure probes:
  - liveness: `/actuator/health/liveness`
  - readiness: `/actuator/health/readiness`
- use `ConfigMap` e `Secret` para variáveis de ambiente
- use `PersistentVolume` para logs e `StatefulSet` apenas se precisar de dados persistentes locais

## AWS Suggestions

- rode com `EKS`
- use `MSK` para Kafka e `Amazon DocumentDB` ou `MongoDB Atlas`
- monitore com `CloudWatch`, `Prometheus` e `Grafana`
- considere `AWS Lambda` para consumers event-driven e `API Gateway` para roteamento

## Escalabilidade e Evolução

- desacople comando e consulta com `CQRS` no futuro
- adicione `event sourcing` para auditoria de ocupação
- use `Kafka Streams` para cálculos em tempo real de capacidade
- separe `ingest`, `occupancy` e `reporting` em microsserviços distintos
