# Calculadora REST

API REST com Spring Boot - TP2 Microsserviços e DevOps

## Endpoints

- GET/POST `/api/calculadora/somar/{a}/{b}`
- GET/POST `/api/calculadora/subtrair/{a}/{b}`
- GET/POST `/api/calculadora/multiplicar/{a}/{b}`
- GET/POST `/api/calculadora/dividir/{a}/{b}`
- GET/POST `/api/calculadora/potencia/{base}/{expoente}`

## Executar

```bash
mvn spring-boot:run
```

## Docker

```bash
docker build -t calculadora-rest .
docker run -p 8080:8080 calculadora-rest
```
