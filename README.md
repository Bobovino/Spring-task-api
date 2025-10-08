# Task API

A simple Spring Boot backend project for task management.

## Prerequisites

- Java 21 (e.g., OpenJDK 21)
- Gradle (Wrapper included, no local installation required)

## Getting Started

1. Clone the repository:
git clone <your-github-link> cd task-api

2. Start the application:
./gradlew bootRun 
Note: If port 8080 is already in use, you can change it in 
`src/main/resources/application.properties` (e.g., `server.port=8081`).

3. Test the API in your browser:

## API Documentation

This project uses [OpenAPI (Swagger UI)](https://swagger.io/) for automatic REST API documentation.

- **Swagger UI:** [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
- The OpenAPI specification is available at `/v3/api-docs`.

### Example Endpoints

- `GET /api/tasks` – Retrieve all tasks
- `POST /api/tasks` – Create a new task
- `PUT /api/tasks/{id}` – Update a task
- `DELETE /api/tasks/{id}` – Delete a task

### Notes

- The API can be tested directly in the browser via Swagger UI.
- You can also run tests using integration test classes provided in the `src/test/java` directory.
