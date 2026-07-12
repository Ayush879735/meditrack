# MediTrack — Medication Reminder & Health Tracking Web App

**SDG Alignment:** SDG 3 — Good Health and Well-being

MediTrack helps patients — especially the elderly and people managing chronic
conditions — take medications on time and keep a simple log of vital health
readings (weight, blood pressure, blood sugar, heart rate), so nothing gets
missed and progress is visible over time.

## Problem

Millions of people, particularly elderly patients and those with chronic
illnesses, miss medication doses simply because there is no reliable
reminder system. Missed or incorrectly timed doses reduce treatment
effectiveness and can lead to complications that were otherwise preventable.
Most patients also have no easy way to track health vitals over time, making
it hard for them or their doctors to notice trends.

## Solution

MediTrack is a full-stack web application where users can:
- Register/login securely (JWT-based authentication)
- Add medications with dosage, frequency, and custom reminder times
- Automatically receive email reminders when a dose is due
- Mark doses as Taken / Missed / Skipped and see adherence history
- Log health vitals (weight, BP, sugar, heart rate) and view trend charts
- View a daily dashboard summarizing today's medications and recent health logs

## Tech Stack

**Frontend:** React 18 (Vite), React Router, Axios, Recharts
**Backend:** Java 17, Spring Boot 3 (Spring Web, Spring Data JPA, Spring
Security, Spring Mail), JWT (jjwt)
**Database:** MySQL 8

## Project Structure

```
meditrack/
├── backend/     Spring Boot REST API
│   └── src/main/java/com/meditrack/
│       ├── controller/   REST endpoints
│       ├── service/      Business logic
│       ├── repository/   Spring Data JPA repositories
│       ├── entity/       JPA entities
│       ├── dto/          Request/response DTOs
│       ├── security/     JWT filter & utilities
│       ├── config/       Security & CORS configuration
│       └── exception/    Global exception handling
└── frontend/    React (Vite) client
    └── src/
        ├── pages/        Login, Register, Dashboard, Medications, HealthLog
        ├── components/   Navbar and shared UI
        ├── context/      Auth context
        └── services/     Axios API client
```

## Running Locally

### Backend
```bash
cd backend
# Create a MySQL database named meditrack_db (auto-created if MySQL user has permission)
# Set DB_USERNAME / DB_PASSWORD / MAIL_USERNAME / MAIL_PASSWORD env vars as needed
mvn spring-boot:run
```
API runs on `http://localhost:8080`

### Frontend
```bash
cd frontend
npm install
npm run dev
```
App runs on `http://localhost:5173`

## API Endpoints (summary)

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/auth/register | Create a new account |
| POST | /api/auth/login | Log in, returns JWT |
| GET | /api/medications | List logged-in user's medications |
| POST | /api/medications | Add a new medication |
| DELETE | /api/medications/{id} | Deactivate a medication |
| PATCH | /api/medications/dose-logs/{id}?status=TAKEN | Mark a dose taken/missed/skipped |
| GET | /api/health-metrics | List logged-in user's health readings |
| POST | /api/health-metrics | Log a new health reading |

## Future Scope

- Native mobile app (Android/iOS) with push notifications
- SMS/WhatsApp reminders for patients without smartphones
- Caregiver/family accounts that can monitor a patient's adherence
- Doctor-facing dashboard for reviewing patient adherence and vitals
- AI-based insights (e.g., flag concerning trends in BP/sugar readings)
- Integration with pharmacy APIs for automatic refill reminders

## License

MIT — free to use for educational purposes.
