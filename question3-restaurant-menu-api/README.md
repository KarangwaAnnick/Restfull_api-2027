# Question 3 — Restaurant Menu API

## How to run

```bash
cd question3-restaurant-menu-api
.\gradlew.bat bootRun
```

App runs on `http://localhost:8083`.

## Endpoints

- **GET** `/api/menu` — all items
- **GET** `/api/menu/{id}` — item by id
- **GET** `/api/menu/category/{category}` — items by category
- **GET** `/api/menu/available?available=true` — items by availability (defaults to true)
- **GET** `/api/menu/search?name={name}` — search by name
- **POST** `/api/menu` — add new item (JSON body)
- **PUT** `/api/menu/{id}/availability` — toggle availability
- **DELETE** `/api/menu/{id}` — delete item

## Status codes used

- **200** OK (GET/PUT)
- **201** Created (POST)
- **204** No Content (DELETE success)
- **404** Not Found (id not found)

