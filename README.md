# SkillSpring — Interactive Learning & Knowledge Platform

A personal learning platform, not a management system and not an e-commerce site.

**Stack:** React + Vite, Java 17 + Spring Boot 3, Spring Security + JWT, Spring Data JPA, MySQL 8.

## Features
- Learner dashboard, weekly activity, learning streak and goals
- Explore learning paths by topic and difficulty
- Lesson reader with completion tracking
- Knowledge-check quizzes and score feedback
- Personal notes, saved learning ideas
- Community discussion feed
- JWT authentication and BCrypt password hashing
- Responsive desktop and mobile interface

No DevOps tools, Docker, Kubernetes, Jenkins, CI/CD or infrastructure-as-code are included.

## Run locally
1. Create the MySQL database/user:
```sql
CREATE DATABASE skillspring;
CREATE USER 'skillspring_user'@'localhost' IDENTIFIED BY 'change_me';
GRANT ALL PRIVILEGES ON skillspring.* TO 'skillspring_user'@'localhost';
FLUSH PRIVILEGES;
```
2. Update credentials in `backend/src/main/resources/application.yml`.
3. Start backend (Java 17+, Maven 3.9+):
```bash
cd backend
mvn spring-boot:run
```
4. Start frontend (Node.js 20+), in another terminal:
```bash
cd frontend
npm install
npm run dev
```
5. Open `http://localhost:5173`.

**Demo login:** `learner@skillspring.local` / `Learn123!`

Change the demo password and JWT secret before production use.

## API
`POST /api/auth/login`; `GET /api/paths`; `GET /api/paths/{id}`; `GET /api/lessons/{id}`; `POST /api/progress/{lessonId}/complete`; `GET /api/progress/me`; `GET|POST /api/notes`; `DELETE /api/notes/{id}`; `GET /api/quizzes/{id}`; `POST /api/quizzes/{id}/attempts`; `GET|POST /api/discussions`.

## Three-tier architecture
React is the presentation layer. Spring Boot controllers, services and repositories form the application layer. MySQL is the data layer. This is a starter project; production use still needs automated tests, password reset/email verification, pagination, content moderation, HTTPS, secure token storage, backups and schema migrations.
