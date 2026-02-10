# Question 2 — Student Registration API

## How to run

```bash
cd question2-student-api
.\gradlew.bat bootRun
```

App runs on `http://localhost:8082`.

## Endpoints

- **GET** `/api/students` — get all students
- **GET** `/api/students/{studentId}` — get student by id
- **GET** `/api/students/major/{major}` — get students by major (path variable)
- **GET** `/api/students/filter?gpa={minGpa}` — filter students with GPA >= minGpa
- **POST** `/api/students` — register new student (JSON body)
- **PUT** `/api/students/{studentId}` — update student info (JSON body)

## Sample requests

- `GET http://localhost:8082/api/students/major/Computer%20Science`
- `GET http://localhost:8082/api/students/filter?gpa=3.5`

Create:

`POST http://localhost:8082/api/students`

```json
{
  "firstName": "Noah",
  "lastName": "Ibrahim",
  "email": "noah@example.com",
  "major": "Computer Science",
  "gpa": 3.7
}
```

## Status codes used

- **200** OK (GET/PUT success)
- **201** Created (POST)
- **404** Not Found (id not found)

