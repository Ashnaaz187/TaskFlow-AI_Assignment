# TaskFlow AI

A full-stack task and productivity manager built with **Java 17, Spring Boot, React, Vite and MongoDB**. It includes JWT authentication, user-owned task CRUD, dashboard statistics, search/filter/sort, and a documented rule-based mock AI assistant.

> **Assignment alignment:** The SyncSaS brief specifies Node.js + Express.js. This version intentionally uses Java + Spring Boot at the candidate's request. It implements the requested functional features using a different backend stack; it is not Node/Express compliant.

## Features
- Registration and login; passwords are BCrypt-hashed.
- JWT authentication; protected task and AI endpoints.
- Create, list, update and delete tasks.
- Priority: LOW / MEDIUM / HIGH. Status: PENDING / IN_PROGRESS / COMPLETED.
- Category, description and optional deadline.
- Search, status filtering and sorting by newest, oldest or deadline.
- Dashboard statistics and completion percentage.
- Mock AI description and task breakdown; no external AI API/key.
- Validation, centralized errors and responsive UI.

## Requirements
Java 17+, Maven 3.8+, Node.js 18+, npm, MongoDB (local or Atlas).

## Run locally
1. Start MongoDB. Default URI: `mongodb://localhost:27017/taskflow`.
2. Backend terminal:
   ```bash
   cd backend
   mvn spring-boot:run
   ```
   API: `http://localhost:8080`.
3. Frontend terminal:
   ```bash
   cd frontend
   npm install
   npm run dev
   ```
   Open `http://localhost:5173`.

Optional backend environment variables: `MONGODB_URI`, `JWT_SECRET` (at least 32 bytes), `JWT_EXPIRATION_MS`, `PORT`. For PowerShell:
```powershell
$env:MONGODB_URI="mongodb://localhost:27017/taskflow"
$env:JWT_SECRET="replace-with-a-long-random-secret-at-least-32-bytes"
mvn spring-boot:run
```
For a different API host, create `frontend/.env` containing `VITE_API_URL=http://localhost:8080/api`, then restart Vite.

## API
All routes use `/api`. Auth endpoints are public; other endpoints require `Authorization: Bearer <JWT>`.

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/auth/register` | Create account |
| POST | `/auth/login` | Sign in |
| GET | `/tasks` | List current user's tasks |
| POST | `/tasks` | Create task |
| PUT | `/tasks/{id}` | Update owned task |
| DELETE | `/tasks/{id}` | Delete owned task |
| POST | `/ai/description` | Mock description |
| POST | `/ai/breakdown` | Mock task breakdown |

Task example:
```json
{"title":"Prepare Java interview","description":"Revise core Java","priority":"HIGH","status":"IN_PROGRESS","category":"Career","deadline":"2026-12-20"}
```
More detail: [API_DOCUMENTATION.md](docs/API_DOCUMENTATION.md).

## Architecture
- `model`: MongoDB User and Task documents.
- `repository`: Spring Data MongoDB repositories.
- `dto`: request/response contracts and validation.
- `security`: JWT generation, filter and user lookup.
- `config`: stateless Spring Security and CORS.
- `service`: authentication, task rules and mock AI.
- `controller`: REST endpoints.
- `exception`: consistent API errors.
- `frontend/src`: React pages, API client, task dialog and responsive styles.

Database details: [DATABASE_SCHEMA.md](docs/DATABASE_SCHEMA.md). Mock AI limitations: [AI_MOCK_SERVICE.md](docs/AI_MOCK_SERVICE.md).

## Manual test checklist
1. Register two users.
2. Sign in as user A and create a task.
3. Sign in as user B; user A's task must not appear.
4. Create, edit and delete tasks.
5. Try each priority/status and a deadline.
6. Search, filter and sort tasks.
7. Generate a description and a breakdown using mock AI.
8. Test duplicate registration and invalid credentials.

## Submission checklist
- Create a public GitHub repository and push meaningful commits.
- Add screenshots or a screen recording in `screenshots/` after running the app.
- Add the SyncSaS GitHub organization link requested by the employer. Verify the exact URL from their instructions before submission.
- Provide repository URL and live demo URL (if deployed) in the application form.
- Explain honestly that this implementation uses Java/Spring Boot instead of the specified Node/Express backend.
- Review and understand the code before confirming independent implementation.

## Security
The fallback JWT secret is for local development only. Use a strong environment secret for any shared deployment. Never commit `.env` files, real secrets, database credentials or tokens. Restrict CORS to your deployed frontend origin before production.
