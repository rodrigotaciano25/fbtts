# FBTTS – Football BeTTing Strategies (REST API)

Backend of the FBTTS mobile app, built as my bachelor's final project in Computer Engineering at Universidade Lusófona (2023–2024). The mobile client (React Native) extends the FBTTS web platform and lets users browse leagues, view matches and manage betting strategies. This repository contains the REST API that serves it.

## Features

- User registration and login with **stateless JWT authentication** (Spring Security, custom security filter, BCrypt password hashing, token expiration).
- Role-based users (`UserRole`) stored in **MongoDB**.
- Endpoints for leagues, betting methods and matches, protected by the JWT filter.
- A **per-user usage credit system** ("clicks") that supports a freemium access model.
- Controller tests with **JUnit, MockMvc and Mockito**.

## Tech stack

- Java 17, Spring Boot 3.2.4 (Web, Security, Validation)
- MongoDB (Spring Data MongoDB)
- `java-jwt` (Auth0) for token generation and validation
- Maven (wrapper included), JUnit 5, Mockito, Spring Security Test

## Project structure

```
src/main/java/com/example/fbtts
├── controller/          REST controllers (auth, user, leagues, methods)
├── entity/              User document
├── infra/security/      SecurityConfiguration, SecurityFilter, TokenService
├── model/               Domain models (leagues, matches, methods, statistics…)
├── repository/          Spring Data repositories
├── security/            DTOs and roles
└── service/             Business logic
src/test/java/...        Controller and user tests
```

## Getting started

### Requirements

- JDK 17
- A running MongoDB instance

### Configuration

Set these environment variables before starting the app:

| Variable | Description |
|---|---|
| `MONGODB_URI` | MongoDB connection string (e.g. `mongodb://localhost:27017/fbtts`) |
| `MONGODB_USERNAME` | MongoDB user |
| `MONGODB_PASSWORD` | MongoDB password |
| `JWT_SECRET` | Secret used to sign JWT tokens. Use a long random value |
| `FBTTS_DATA_DIR` | Folder with the league/method JSON data files (default `./data`) |

### Run

```bash
./mvnw spring-boot:run
```

The API starts on `http://localhost:8080`.

### Test

```bash
./mvnw test
```

## API overview

Everything except `POST /auth/**` requires the header `Authorization: Bearer <token>`.

| Method | Endpoint | Description |
|---|---|---|
| POST | `/auth/register` | Create a user (`username`, `email`, `password`, `role`) |
| POST | `/auth/login` | Log in with `email` and `password`; returns the user and a JWT |
| GET | `/leagues` | List of leagues |
| GET | `/leaguedetailed` | Detailed data for a league |
| GET | `/methods` | Betting methods |
| GET | `/methods/matches` | Matches for the betting methods |
| GET | `/{email}/cliques` | Remaining usage credits for a user |
| POST | `/{email}/decrement-clicks` | Spend one credit |

Example:

```http
POST /auth/login
Content-Type: application/json

{ "email": "user@example.com", "password": "your-password" }
```

## Known limitations

This was a university project and I know where it falls short:

- The league and method endpoints serve JSON files from `FBTTS_DATA_DIR` (default `./data`). The data files are not part of this repository, so those endpoints return an error until you provide them, and the tests that depend on them are skipped.
- The test suite is small (controller tests plus a user-credit test) and does not cover the services.

## Author

Rodrigo Taciano: [LinkedIn](https://linkedin.com/in/rodrigo-taciano) · [GitHub](https://github.com/rodrigotaciano25)
