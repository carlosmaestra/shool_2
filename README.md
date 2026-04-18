# School API — CRUD + Async Operation

This project is a small Spring Boot API built in two stages.  
First, you set up a basic CRUD for schools and students.  
Then you extend it with an asynchronous operation that simulates a slow background process.

## How to run the project

### Requirements
- Java 17+
- Gradle 
- Docker 
### Running on Docker
docker-compose up --build

## Swagger URL:
http://localhost:8080/swagger-ui.html

## Endpoint List
GET    /schools
POST   /schools
GET    /schools/{id}
PUT    /schools/{id}
DELETE /schools/{id}

GET    /students
POST   /students
GET    /students/{id}
PUT    /students/{id}
DELETE /students/{id}
POST /students/enlist
GET /students/enlist/{operationId}
