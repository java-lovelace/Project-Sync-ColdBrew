# ProjectSync: Project Management System

ProjectSync is an internal tool designed to register and track active projects within an organization. It provides a simple and effective way to manage essential project information through a RESTful backend and a clean, functional frontend.

This project was developed to demonstrate skills in database integration with a cloud provider, ORM implementation, version control with Git Flow, and collaborative testing.

---

## Table of Contents

1.  [Features](#features)
2.  [Tech Stack](#tech-stack)
3.  [Prerequisites](#prerequisites)
4.  [Setup and Execution](#setup-and-execution)
    -   [Backend Setup (IntelliJ IDEA)](#backend-setup-intellij-idea)
    -   [Frontend Setup (Visual Studio Code)](#frontend-setup-visual-studio-code)
5.  [API Endpoints](#api-endpoints)
6.  [Testing](#testing)
7.  [Team Roles and Responsibilities](#team-roles-and-responsibilities)
8.  [Lessons Learned](#lessons-learned)

---

## Features

-   **CRUD Operations**: Full support for creating, reading, updating, and deleting projects.
-   **REST API**: A well-defined API for easy integration and management.
-   **Simple Frontend**: A user-friendly interface to visually manage projects.
-   **Cloud Database Integration**: Connects to a PostgreSQL database hosted on Supabase.
-   **ORM**: Uses Spring Data JPA and Hibernate for object-relational mapping.
-   **Auditing**: Automatically tracks creation and update timestamps for each project.

---

## Tech Stack

| Category          | Technology                                    |
| ----------------- | --------------------------------------------- |
| **Backend**       | Java 21, Spring Boot 3, Spring Data JPA       |
| **Database**      | PostgreSQL (hosted on Supabase)               |
| **Testing**       | JUnit 5, Mockito                              |
| **Frontend**      | HTML, CSS, JavaScript (ES6)                   |
| **UI Framework**  | Bootstrap 5                                   |
| **Build Tool**    | Maven                                         |

---

## Prerequisites

Before you begin, ensure you have the following installed:

-   **Java JDK 21**: To run the backend application.
-   **Maven**: To manage project dependencies and build.
-   **Supabase Account**: To host the PostgreSQL database.
-   **IntelliJ IDEA**: Recommended IDE for the backend.
-   **Visual Studio Code**: Recommended for the frontend.
-   **Live Server Extension**: For VS Code to serve the frontend files.
-   **Git**: For version control.

---

## Setup and Execution

Follow these steps to get the project up and running on your local machine.

### Backend Setup (IntelliJ IDEA)

1.  **Clone the Repository**
    ```sh
    git clone <your-repository-url>
    cd projectsync-backend
    ```

2.  **Configure the Database with Supabase**
    -   Go to your [Supabase Dashboard](https://supabase.com/dashboard) and create a new project.
    -   Navigate to **Project Settings > Database**.
    -   Under **Connection string**, find the URI that starts with `postgres://`.
    -   Use these details to fill in the `src/main/resources/application.properties` file.

    ```properties
    # PostgreSQL Database Connection (Supabase)
    spring.datasource.url=jdbc:postgresql://[YOUR_SUPABASE_HOST]:5432/postgres
    spring.datasource.username=postgres
    spring.datasource.password=[YOUR_SUPABASE_PASSWORD]

    # JPA/Hibernate Configuration
    spring.jpa.hibernate.ddl-auto=update
    spring.jpa.show-sql=true
    spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
    ```
    *Replace `[YOUR_SUPABASE_HOST]` and `[YOUR_SUPABASE_PASSWORD]` with your actual credentials from the Supabase dashboard.*

3.  **Run the Application**
    -   Open the project in IntelliJ IDEA.
    -   Allow Maven to download all required dependencies.
    -   Navigate to `src/main/java/com/projectsync/projectsync/ProjectSyncApplication.java`.
    -   Right-click on the file and select **Run 'ProjectSyncApplication'**.
    -   The backend will start on `http://localhost:8080`.

### Frontend Setup (Visual Studio Code)

*The frontend files (`index.html`, `style.css`, `script.js`) should be in a separate folder outside the backend project directory.*

1.  **Open the Frontend Folder**
    -   Open the folder containing the frontend files in Visual Studio Code.

2.  **Verify the API URL**
    -   Open `script.js` and ensure the `apiUrl` constant points to your running backend:
      ```javascript
      const apiUrl = 'http://localhost:8080/api/projects';
      ```

3.  **Run with Live Server**
    -   Make sure you have the **Live Server** extension installed in VS Code.
    -   Right-click on the `index.html` file and select **Open with Live Server**.
    -   Your browser will open the application, ready to connect to the backend.

---

## API Endpoints

The backend provides the following REST endpoints under the base path `/api/projects`:

| Method   | Endpoint      | Description                  |
| -------- | ------------- | ---------------------------- |
| `GET`    | `/`           | Get all projects.            |
| `GET`    | `/{id}`       | Get a single project by ID.  |
| `POST`   | `/`           | Create a new project.        |
| `PUT`    | `/{id}`       | Update an existing project.  |
| `DELETE` | `/{id}`       | Delete a project by ID.      |

---

## Testing

This project includes both unit and integration tests to ensure code quality and correctness.

-   **Unit Tests**: Validate the business logic in the service layer.
-   **Integration Tests**: Verify the behavior of the REST controller and API endpoints.

To run all tests, open the project in IntelliJ IDEA, right-click the `src/test/java` directory, and select **Run 'All Tests'**.

---

## Team Roles and Responsibilities

-   **Jefferson Molina**: Backend Development (Java, Spring Boot, API design, database integration).
-   **Juan Pablo Rico**: Frontend Development (HTML, CSS, JavaScript, Bootstrap, API consumption).
-   **Michael**: Quality Assurance (Unit testing, integration testing, and validation).

---

