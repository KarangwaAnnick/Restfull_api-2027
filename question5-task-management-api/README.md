# Question 5 — Task Management API

## How to run

```bash
cd question5-task-management-api
.\gradlew.bat bootRun
```

App runs on `http://localhost:8085`.

## Endpoints

- **GET** `/api/tasks` — get all tasks
- **GET** `/api/tasks/{taskId}` — get task by id
- **GET** `/api/tasks/status?completed={true|false}` — filter by completion status
- **GET** `/api/tasks/priority/{priority}` — filter by priority (LOW/MEDIUM/HIGH)
- **POST** `/api/tasks` — create task (JSON body)
- **PUT** `/api/tasks/{taskId}` — update task (JSON body)
- **PATCH** `/api/tasks/{taskId}/complete` — mark task completed
- **DELETE** `/api/tasks/{taskId}` — delete task

## Status codes used

- **200** OK (GET/PUT/PATCH)
- **201** Created (POST)
- **204** No Content (DELETE success)
- **404** Not Found (id not found)

