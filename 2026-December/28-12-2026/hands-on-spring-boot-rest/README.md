# Hands-on Work with Spring Boot REST

A Student REST API made with Spring Boot, Spring Data JPA and MySQL.

**Name:** Praneeth Gadipudi

## Endpoints

| Method | URL | What it does |
|--------|-----|--------------|
| GET | `/students/hello` | welcome message |
| POST | `/students` | add a student |
| GET | `/students` | get all students |
| GET | `/students?course=Java` | get students of one course |
| GET | `/students/{id}` | get one student |
| PUT | `/students/{id}` | update a student |
| DELETE | `/students/{id}` | delete a student |

Status codes: `201` created, `400` wrong data, `404` student not found, `409` roll number already exists.

## How to run

Needs Java 21.

With MySQL running on port 3306 (the `college` database is created automatically):

```
export DB_USERNAME=root
export DB_PASSWORD=your_password
./mvnw spring-boot:run
```

Without MySQL, using the H2 in-memory database (data is lost when the app stops):

```
./mvnw spring-boot:run -Dspring-boot.run.profiles=h2
```

Run the tests (these use H2):

```
./mvnw test
```

## Example

```
curl -X POST http://localhost:8080/students \
  -H "Content-Type: application/json" \
  -d '{"rollNo": "CS101", "name": "Ravi", "course": "Java", "marks": 82.5}'
```

```json
{"id": 1, "rollNo": "CS101", "name": "Ravi", "course": "Java", "marks": 82.5}
```

## Project structure

- `model/Student.java` - entity mapped to the `students` table, with validation
- `repository/StudentRepository.java` - database access using `JpaRepository`
- `controller/StudentController.java` - the REST endpoints
