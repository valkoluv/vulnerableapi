# Practical Work #7: Vulnerable REST API

## Description
This project is a **deliberately vulnerable REST API** built with Spring Boot. It was created as part of Practical Work #7 to demonstrate common security flaws outlined in the **OWASP API Security Top 10 (2023)**.

The application is a simple "To-Do List" service that allows users to create, read, update, and delete tasks. However, it lacks essential security mechanisms such as authentication, authorization, and input validation.

**⚠️ WARNING: DO NOT USE THIS CODE IN PRODUCTION. IT IS INTENTIONALLY INSECURE.**

## Tech Stack
* **Language:** Java 17+
* **Framework:** Spring Boot 3.x (Web, Data JPA)
* **Database:** H2 (In-memory)
* **Build Tool:** Maven

## Getting Started

### Prerequisites
* JDK 17 or higher
* Maven

### Installation & Running
1.  Clone the repository:
    ```bash
    git clone https://github.com/valkoluv/vulnerableapi.git
    ```
2.  Navigate to the project directory:
    ```bash
    cd vulnerableapi
    ```
3.  Run the application:
    ```bash
    mvn spring-boot:run
    ```

The API will start at `http://localhost:8080`.

### Pre-loaded Data
On startup, the application loads demo data for testing vulnerabilities:
* **User 1** owns Tasks with IDs: `1`, `2`
* **User 2** owns Tasks with IDs: `3`, `4`

## API Endpoints

| Method | Endpoint          | Description              |
| :---   | :---              | :---                     |
| GET    | `/api/tasks`      | Get all tasks            |
| GET    | `/api/tasks/{id}` | Get a specific task      |
| POST   | `/api/tasks`      | Create a new task        |
| PUT    | `/api/tasks/{id}` | Update an existing task  |
| DELETE | `/api/tasks/{id}` | Delete a task            |

### Example Payload (POST)
```json
{
  "title": "Learn API Security",
  "description": "Study OWASP Top 10",
  "userId": 1
}
````

-----

## 🚨 Implemented Vulnerabilities

This application demonstrates the following security flaws from the OWASP API Security Top 10:

### 1\. API1:2023 - Broken Object Level Authorization (BOLA)

  * **Description:** The API does not verify if the user requesting a resource is the actual owner of that resource.
  * **Exploit:** A user (e.g., User ID 1) can access or delete User ID 2's tasks simply by guessing the task ID in the URL.
  * **Example:** Sending `GET /api/tasks/3` returns a task belonging to User 2, even if the requester should only see User 1's data.

### 2\. API2:2023 - Broken Authentication

  * **Description:** The API has no authentication mechanism. There are no login endpoints, JWT tokens, or password checks.
  * **Exploit:** Any anonymous user on the internet can create, edit, or delete tasks within the system.

### 3\. API3:2023 - Broken Object Property Level Authorization (Excessive Data Exposure)

  * **Description:** The API returns the full database entity to the client, including sensitive internal fields that should be hidden.
  * **Exploit:** Inspecting the JSON response of `GET /api/tasks/{id}` reveals fields like `internalNotes` (containing secret admin comments) and `createdByIP` (exposing private IP addresses).

### 4\. Lack of Input Validation

  * **Description:** The API accepts any input without checking for constraints (length, empty values, format).
  * **Exploit:** A user can send a `POST` request with an empty `title` or a `description` that is excessively long, potentially causing UI issues or database errors.

-----

## Testing Instructions (Postman)

1.  **Test BOLA:** Try to access `GET http://localhost:8080/api/tasks/3` (User 2's task).
2.  **Test Data Exposure:** Check the response body for `internalNotes`.
3.  **Test No Validation:** Send a POST request with an empty title string `""`.
4.  **Test No Auth:** Send a DELETE request to `http://localhost:8080/api/tasks/1` without any headers.
