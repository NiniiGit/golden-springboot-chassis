# golden-springboot-chassis

Golden Spring Boot chassis with CI/CD defaults, actuator, tests, and Docker build.

## Prerequisites

- JDK 17
- Maven 3.9+
- Docker (optional, for container build/run)

## Build and test

```
mvn test
mvn -B -ntp test jacoco:report
```

## Run locally

```
mvn spring-boot:run
```

Endpoints:

- `http://localhost:8080/hello`
- `http://localhost:8080/actuator/health`
- `http://localhost:8080/actuator/health/liveness`
- `http://localhost:8080/actuator/health/readiness`

## Docker

```
docker build -t golden-springboot-chassis:local .
docker run -p 8080:8080 golden-springboot-chassis:local
```

## CI

Reusable workflows are sourced from `NiniiGit/my-gha-modules` via `.github/workflows/ci.yml`.
