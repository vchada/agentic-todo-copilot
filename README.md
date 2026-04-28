# Agentic Todo Copilot

Runnable Spring Boot mini-app that turns a natural-language goal into a proposed task plan and lets the user create tasks.

## Run

```bash
mvn spring-boot:run
```

Open `http://localhost:8080`.

## Tech Stack

- Java 21
- Spring Boot 3.5.x
- Spring Web and Bean Validation
- Browser UI served from Spring Boot static resources

## What I Am Learning

- Agentic workflow shape: goal, plan, guardrail, human approval.
- REST API design for task-management actions.
- Separating AI-proposed changes from user-approved changes.

## APIs

- `GET /api/tasks`
- `POST /api/tasks`
- `POST /api/copilot/plan`
