# spring-car-marketplace

REST API for managing a car marketplace — cars and their owners. Built to demonstrate layered Spring Boot architecture with three swappable persistence backends.

## Tech Stack

- Java 17
- Spring Boot 2.6
- Spring Data JPA / Hibernate
- Raw JDBC + HikariCP connection pool
- MySQL 5/8
- Lombok
- MapStruct
- Bean Validation (JSR-380)

## Architecture

```
controller/ → dto/ → mapper/ → dao/ → model/
```

Three DAO implementations selectable via Spring profile:

| Profile | Backend |
|---------|---------|
| `mem`   | In-memory `HashMap` (default, no DB needed) |
| `jdbc`  | Raw JDBC with HikariCP |
| `jpa`   | Spring Data JPA / Hibernate |

## Running

### In-memory (no database required)

```bash
./gradlew bootRun
```

Starts on `http://localhost:8081`

### MySQL (jdbc or jpa profile)

1. Create database: `CREATE DATABASE car_marketplace;`
2. Run with credentials:

```bash
DB_PASSWORD=yourpassword ./gradlew bootRun --args='--spring.profiles.active=jpa'
```

## API Endpoints

### Cars

| Method | Path | Description |
|--------|------|-------------|
| GET    | `/cars` | List all cars |
| GET    | `/cars/{id}` | Get car by id |
| POST   | `/cars` | Create car |
| PUT    | `/cars/{id}` | Update car |
| DELETE | `/cars/{id}` | Delete car |

### Users

| Method | Path | Description |
|--------|------|-------------|
| GET    | `/users` | List all users |
| GET    | `/users/{id}` | Get user by id |
| POST   | `/users` | Create user |
| PUT    | `/users/{id}` | Update user |
| DELETE | `/users/{id}` | Delete user |

### Cars by User

| Method | Path | Description |
|--------|------|-------------|
| GET    | `/api/user/{userId}/cars` | List user's cars |
| POST   | `/api/user/{userId}/cars` | Add car to user |

## Known Limitations

- Passwords stored in plaintext — not production-ready; BCrypt hashing planned
- No authentication or authorization (Spring Security not yet integrated)
- No unit or integration tests
- Spring Boot 2.6 is EOL — upgrade to 3.x planned
- MySQL connector 5.1.49 — upgrade to 8.x planned

## License

MIT
