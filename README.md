# Activity Tracker Backend API

A simple Spring Boot REST API built for managing sample user activity records.

**Note:** All records used in this project are fictional practice data stored in memory. No live database or real user information is used.

## Tech Stack
- Java
- Spring Boot (Spring Web)
- Maven

## How to Run
1. Open the project in VS Code or IntelliJ IDEA.
2. Run `ActivityTrackerApplication.java`.
3. The server will start on `http://localhost:8080`.

## API Routes
- `GET /api/activities` - Get all sample activities
- `GET /api/activities/{id}` - Get one activity by ID
- `POST /api/activities` - Add a new activity
- `PUT /api/activities/{id}` - Update activity status
