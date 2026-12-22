# OrderFlow

An order-processing system built as a portfolio project: catalogue, order, payment and inventory services coordinated by an orchestrated saga with a transactional outbox, a CQRS read model, Keycloak SSO at the gateway, and an AI support assistant (RAG over policy docs, tool calling, MCP server). Deployed to AWS with CDK.

## Stack

- Java 21, Spring Boot 4.x, Spring AI 2.0.1
- PostgreSQL + pgvector, Flyway
- RabbitMQ or Kafka
- Keycloak (OAuth2/OIDC)
- Docker Compose and Testcontainers locally; AWS (ECS Fargate, RDS, SQS/SNS, CDK in Java) in the cloud

## Layout

| Path | What it holds |
| --- | --- |
| `catalog-service/` | Catalogue service (caching labs) |
| `assistant-service/` | Spring AI support assistant |
| `evals/cases.yaml` | Eval set for the assistant: question, source passage or unanswerable |
| `quiz/missed.md` | Questions missed in daily quizzes and weekly tests, answered in my own words |

## Status

Week 1 of 16. Progress is tracked weekly.
