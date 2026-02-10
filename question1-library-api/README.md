# Question 1 — Library Book Management API

## How to run

```bash
cd question1-library-api
.\gradlew.bat bootRun
```

App runs on `http://localhost:8081`.

## Endpoints

- **GET** `/api/books`  
  Returns all books.  

- **GET** `/api/books/{id}`  
  Returns one book by id.

- **GET** `/api/books/search?title={title}`  
  Search books by title (contains, case-insensitive).

- **POST** `/api/books`  
  Adds a new book (JSON body). If `id` is missing, it is auto-generated.

- **DELETE** `/api/books/{id}`  
  Deletes a book by id.

## Sample requests

### GET all

`GET http://localhost:8081/api/books`

### GET by id

`GET http://localhost:8081/api/books/1`

### Search

`GET http://localhost:8081/api/books/search?title=clean`

### Create

`POST http://localhost:8081/api/books`

Body:

```json
{
  "title": "Domain-Driven Design",
  "author": "Eric Evans",
  "isbn": "978-0321125217",
  "publicationYear": 2003
}
```

## Status codes used

- **200** OK (GET)
- **201** Created (POST)
- **204** No Content (DELETE success)
- **404** Not Found (id not found)

