# First Java CRUD REST Application

A Spring Boot web and REST API application for managing student records, built with Java, Spring Web, Spring Data JPA, Thymeleaf, and an H2 in-memory database.

- **Author (Student ID):** Kamal Abbasli (`73740`)
- **Partner (Student ID):** `74025`

## Features

- **Web UI (`/students`):** Create, view, edit, and delete student records in the browser.
- **REST API (`/api/students`):** Full JSON CRUD endpoints with input validation and proper HTTP status codes (`200`, `201`, `204`, `400`, `404`).
- **Application Metadata (`/api/info`):** Returns student ID, application name, and version.
- **Statistics Endpoint (`/api/students/statistics`):** Added via collaborative GitHub Pull Request workflow.

## REST API Endpoints

| Method | Endpoint | Description | Status Codes |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/students` | Get all students (supports `?name=` search filter) | `200 OK` |
| `GET` | `/api/students/{id}` | Get a single student by ID | `200 OK`, `404 Not Found` |
| `POST` | `/api/students` | Create a new student | `201 Created`, `400 Bad Request` |
| `PUT` | `/api/students/{id}` | Update an existing student | `200 OK`, `400 Bad Request`, `404 Not Found` |
| `DELETE` | `/api/students/{id}` | Delete a student by ID | `204 No Content`, `404 Not Found` |
| `GET` | `/api/info` | Get application and student info | `200 OK` |
| `GET` | `/api/students/statistics` | Get database statistics and contributor ID | `200 OK` |

## Collaborative Pull Requests

- **PR Merged into This Repository (by `74025`):** https://github.com/Kamal-Abbasli-73740/First-Java-CRUD-REST/pull/1
- **PR Opened on Partner's Repository (by `74025` / `73740`):** [PASTE-PARTNER-PR-LINK-HERE]

## Screenshots (`/doc`)

- **Web UI (`/students`):** `doc/Student_Manager_web_page.png`
- **App Info & Statistics Endpoints (`/api/info`, `/api/students/statistics`):** `doc/JSON_response.png`
- **Students List Endpoint (`/api/students`):** `doc/JSON_student_list.png`
- **Merged Pull Request (This Repository):** `doc/My_PR.png`
- **Pull Request on Partner's Repository:** `doc/Partner_PR.png`

## Running the Application

1. Open the project in IntelliJ IDEA or run via Maven:
   ```bash
   ./mvnw spring-boot:run
