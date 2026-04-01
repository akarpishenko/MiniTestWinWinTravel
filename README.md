# Mini Test: Two Spring Boot Apps with Postgres and Docker

## Overview 
This project contains 2 microservices
- auth-api (port 8080)
- data-api (port 8081)
- PostgreSQL database  
  These services communicate via Docker network
## Endpoints
- Register: POST /api/auth/register { email, password }
- Login: POST /api/auth/login { email, password }
- Process text: POST /api/process { text: string } 
## Configuration
The project uses environment variables:  
- POSTGRES_URL
- POSTGRES_USER
- POSTGRES_PASSWORD
- JWT_SECRET
- INTERNAL_TOKEN
- DATA_API_URL  
They are defined in .env file.
## Start the program via Docker:
```angular2html
./mvnw clean package -DskipTests
docker compose up --build
```
