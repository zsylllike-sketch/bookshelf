# Bookshelf

A personal book tracking web app built with Spring Boot. Users can search books via the Open Library API, save them to a personal collection, and manage ratings and notes.

## Features

- **User authentication** — register and login with Spring Security (BCrypt password hashing)
- **Per-user collections** — each user sees only their own books
- **Book search** — powered by the [Open Library API](https://openlibrary.org/developers/api) (no API key required)
- **Collection management** — save, edit (rating + notes), and delete books
- **Duplicate prevention** — cannot save the same book twice per user
- **REST API** — JSON endpoints for programmatic access
- **MySQL + Docker** — production-style persistence with docker-compose

## Tech Stack

| Layer | Technology |
|-------|-----------|
| Backend | Spring Boot 4, Spring MVC, Spring Security |
| ORM | Spring Data JPA + Hibernate |
| Database | MySQL 8 |
| Templates | Thymeleaf |
| External API | Open Library REST API (via RestTemplate) |
| Build | Maven |
| Deploy | Docker + docker-compose |

## Getting Started

### Run locally (requires MySQL)

```bash
# Start MySQL
brew services start mysql

# Build and run
./mvnw spring-boot:run
```

App runs at `http://localhost:8084`

### Run with Docker

```bash
# Build the jar first
./mvnw clean package -DskipTests

# Start everything
docker-compose up --build
```

App runs at `http://localhost:8084`

## REST API

Base URL: `/api/books`

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/books` | Get current user's books |
| GET | `/api/books/{id}` | Get book by ID |
| POST | `/api/books` | Add a book (JSON body) |
| DELETE | `/api/books/{id}` | Delete a book |

Example request body for POST:
```json
{
  "title": "The Great Gatsby",
  "author": "F. Scott Fitzgerald",
  "publisher": "Scribner",
  "rating": 5,
  "notes": "Classic American novel"
}
```

## Project Structure

```
src/main/java/com/zsy/bookshelf/
├── book/
│   ├── Book.java              # Entity
│   ├── BookRepository.java    # JPA repository
│   ├── BookService.java       # Business logic + Open Library API calls
│   ├── BookController.java    # Web (Thymeleaf) routes
│   └── BookapiCtrl.java       # REST API routes
└── user/
    ├── User.java              # Entity
    ├── UserRepository.java    # JPA repository
    ├── UserService.java       # UserDetailsService impl
    ├── AuthController.java    # /login, /register routes
    ├── SecurityConfig.java    # Spring Security config
    └── PasswordConfig.java    # BCryptPasswordEncoder bean
```
