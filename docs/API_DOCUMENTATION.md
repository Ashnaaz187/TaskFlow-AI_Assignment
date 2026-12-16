# TaskFlow AI — API Documentation

Base URL: `http://localhost:8080/api`

## Authentication
`POST /auth/register`
```json
{"name":"Alex Example","email":"alex@example.com","password":"Passw0rd!"}
```
`POST /auth/login`
```json
{"email":"alex@example.com","password":"Passw0rd!"}
```
Success response: `{"token":"<JWT>","id":"<user-id>","name":"Alex Example","email":"alex@example.com"}`.

Send `Authorization: Bearer <JWT>` for all endpoints below.

## Tasks
Task request:
```json
{"title":"Prepare Java interview","description":"Revise Java topics","priority":"HIGH","status":"PENDING","category":"Career","deadline":"2026-12-20"}
```
- `GET /tasks`: list current user's tasks.
- `POST /tasks`: create a task.
- `PUT /tasks/{id}`: update a task owned by the current user.
- `DELETE /tasks/{id}`: delete a task owned by the current user.

Priority: `LOW`, `MEDIUM`, `HIGH`. Status: `PENDING`, `IN_PROGRESS`, `COMPLETED`. Deadline is optional ISO date `YYYY-MM-DD`.

## Mock AI
`POST /ai/description` body `{"title":"Prepare Java interview"}`.
`POST /ai/breakdown` body `{"title":"Prepare Java interview","details":"Revise Java, SQL and Spring"}`.
Responses include `mode: MOCK_AI` and a notice that results are template-based.

## Errors
Validation/business errors return HTTP 400:
```json
{"timestamp":"2026-12-16T12:00:00Z","status":400,"error":"Explanation"}
```
Unexpected server errors return HTTP 500 with a generic message. Missing/invalid authentication is rejected by Spring Security.
