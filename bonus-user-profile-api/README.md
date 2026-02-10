# Bonus — User Profile API (with Response Wrapper)

## How to run

```bash
cd bonus-user-profile-api
.\gradlew.bat bootRun
```

App runs on `http://localhost:8086`.

## Endpoints (wrapped responses)

- **GET** `/api/users` — get all user profiles
- **GET** `/api/users/{userId}` — get user by id
- **POST** `/api/users` — create user (JSON body)
- **PUT** `/api/users/{userId}` — update user (JSON body)
- **DELETE** `/api/users/{userId}` — delete user
- **GET** `/api/users/search?username={u}&country={c}&minAge={min}&maxAge={max}` — search by username/country/age range (any param optional)
- **PATCH** `/api/users/{userId}/activate?active={true|false}` — activate/deactivate

## Status codes used

- **200** OK (GET/PUT/PATCH)
- **201** Created (POST)
- **204** No Content (DELETE success)
- **404** Not Found (id not found)

