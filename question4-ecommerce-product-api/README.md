# Question 4 — E-Commerce Product API

## How to run

```bash
cd question4-ecommerce-product-api
.\gradlew.bat bootRun
```

App runs on `http://localhost:8084`.

## Endpoints

- **GET** `/api/products` — all products (optional pagination: `?page={page}&limit={limit}`)
- **GET** `/api/products/{productId}` — product details
- **GET** `/api/products/category/{category}` — products by category
- **GET** `/api/products/brand/{brand}` — products by brand
- **GET** `/api/products/search?keyword={keyword}` — keyword search in name/description
- **GET** `/api/products/price-range?min={min}&max={max}` — products in price range
- **GET** `/api/products/in-stock` — products with `stockQuantity > 0`
- **POST** `/api/products` — add new product (JSON body)
- **PUT** `/api/products/{productId}` — update product details (JSON body)
- **PATCH** `/api/products/{productId}/stock?quantity={quantity}` — update stock quantity
- **DELETE** `/api/products/{productId}` — delete product

## Status codes used

- **200** OK (GET/PUT/PATCH)
- **201** Created (POST)
- **204** No Content (DELETE success)
- **404** Not Found (id not found)

