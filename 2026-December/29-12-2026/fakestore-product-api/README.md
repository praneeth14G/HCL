# FakeStore Product API

A Product REST API made with Spring Boot, Spring Data JPA and MySQL. It also reads products from [FakeStore API](https://fakestoreapi.com) and can import them into its own database.

**Name:** Praneeth Gadipudi

## Endpoints

### Products (our database)

| Method | URL | What it does | Success |
|--------|-----|--------------|---------|
| POST | `/products` | create a product | `201` |
| GET | `/products` | get all products, page by page | `200` |
| GET | `/products/{id}` | get one product | `200` |
| PUT | `/products/{id}` | update a product | `200` |
| DELETE | `/products/{id}` | delete a product | `204` |

### FakeStore

| Method | URL | What it does | Success |
|--------|-----|--------------|---------|
| GET | `/fakestore/products` | live products from FakeStore | `200` |
| GET | `/fakestore/products?category=electronics` | products of one category | `200` |
| GET | `/fakestore/products/{id}` | one FakeStore product | `200` |
| POST | `/fakestore/import` | save FakeStore products in our database, existing ones are skipped | `200` |

## Pagination

`GET /products?page=0&size=5&sortBy=price&direction=desc`

| Param | Default | Allowed |
|-------|---------|---------|
| `page` | 0 | 0 or more |
| `size` | 10 | 1 to 100 |
| `sortBy` | id | id, title, price, category |
| `direction` | asc | asc, desc |

The response has `content`, `page`, `size`, `totalElements`, `totalPages` and `last`.

## Validation

- `title` - required, max 255 characters, must be unique
- `price` - required, greater than 0, max 2 decimals
- `category` - required, max 255 characters
- `description` - optional, max 2000 characters
- `image` - optional, must be a URL

## Errors

All errors are handled in `GlobalExceptionHandler` and have the same format:

```json
{
  "timestamp": "2026-12-29T14:05:59.621337",
  "status": 400,
  "error": "Bad Request",
  "message": "validation failed",
  "path": "/products",
  "errors": {
    "price": "price must be greater than 0",
    "title": "title is required"
  }
}
```

| Status | When |
|--------|------|
| `400` | wrong data, wrong page params, invalid JSON |
| `404` | product or URL not found |
| `405` / `415` | wrong HTTP method / body is not JSON |
| `409` | title already exists |
| `500` | unexpected error |
| `502` | FakeStore API is not reachable |

## How to run

Needs Java 21.

With MySQL running on port 3306 (the `fakestore` database is created automatically):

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

## Testing with Postman

Import `postman/FakeStore-Product-API.postman_collection.json` in Postman, start the app and run the whole collection in order. It has 21 requests with checks for success and error cases.

The same collection can be run from the terminal with Newman:

```
npx newman run postman/FakeStore-Product-API.postman_collection.json
```

Output of the last Newman run (with MySQL) is in `postman/test-results.txt`.

## Project structure

- `controller/` - REST endpoints
- `service/ProductService.java` - product logic and import
- `client/FakeStoreClient.java` - calls FakeStore API using `RestClient`
- `repository/ProductRepository.java` - database access using `JpaRepository`
- `model/Product.java` - entity mapped to the `products` table
- `dto/` - request and response objects
- `exception/` - custom exceptions and `GlobalExceptionHandler`
