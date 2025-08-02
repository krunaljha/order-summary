# 🛒 E-Commerce Order Placement API

This is a Spring Boot-based back-end application that handles order placement functionality for an e-commerce system. It enables users to place orders, validates product stock, simulates payment processing, and persists order information securely.

---

## 📌 Overview of the Project and Its Functionality

* Provides an API for users to place orders for products.
* Ensures sufficient product stock before confirming the order.
* Applies transactional processing to prevent inconsistencies.
* Locks product rows during order placement to handle concurrent requests.
* Simulates payment logic and marks orders as `PAID` or `FAILED`.
* Saves order and order item data to the database.

---

## 🧩 Description of Services/Components

### 1. **Controller Layer**

#### 🔹 `OrderController`

* Endpoint: `POST /api/orders`
* Accepts order placement requests.
* Delegates to the service layer.
* Handles exceptions and returns appropriate responses.

### 2. **Service Layer**

#### 🔹 `OrderService`

* Core business logic:

    * Validates input.
    * Locks product rows for stock consistency.
    * Deducts stock.
    * Calculates total.
    * Simulates payment.
    * Saves order and items.

#### 🔹 `PaymentService`

* Simulates payment handling (always successful by default).
* Easily extendable for real payment integrations.

### 3. **Persistence Layer**

#### 🔹 Repositories

* `UserRepository`, `ProductRepository`, `OrderRepository`
* Extend Spring Data JPA for easy DB access.
* `ProductRepository.findByIdForUpdate()` uses pessimistic locking.

### 4. **Entity Layer**

* `User`: The customer placing the order.
* `Product`: Product with price and stock.
* `Order`: Represents the order transaction.
* `OrderItem`: Represents individual items in the order.

### 5. **DTOs**

#### 🔹 `OrderRequest`

```json
{
  "user_id": 1,
  "items": [
    { "product_id": 101, "quantity": 2 },
    { "product_id": 105, "quantity": 1 }
  ]
}
```

#### 🔹 `OrderResponse`

```json
{
  "order_id": 1001,
  "order_status": "PAID",
  "message": "Success"
}
```

---

## 📦 Sample REST Endpoint Documentation

### 🛒 `POST /api/orders`

#### ▶ **Description**: Place a new order

### ✅ Request Body

```json
{
  "user_id": 1,
  "items": [
    { "product_id": 101, "quantity": 2 },
    { "product_id": 105, "quantity": 1 }
  ]
}
```

### ✅ Success Response (200 OK)

```json
{
  "order_id": 1001,
  "order_status": "PAID",
  "message": "Success"
}
```

### ⚠️ Out-of-Stock Response (409 Conflict)

```json
{
  "order_id": null,
  "order_status": "FAILED",
  "message": "Product out of stock: Diamond Necklace"
}
```

### ⚠️ Empty Order Items (400 Bad Request)

```json
{
  "timestamp": "2025-08-02T14:30:00.000+00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Order must contain at least one item",
  "path": "/api/orders"
}
```

### ⚠️ Payment Failed Response (200 OK)

```json
{
  "order_id": 1002,
  "order_status": "FAILED",
  "message": "Payment failed"
}
```

### ⚠️ User Not Found (404 Not Found)

```json
{
  "timestamp": "2025-08-02T14:32:00.000+00:00",
  "status": 404,
  "error": "Not Found",
  "message": "User not found",
  "path": "/api/orders"
}
```

---

## 🔧 Tech Stack

| Layer      | Technology          |
| ---------- |---------------------|
| Language   | Java 17+            |
| Framework  | Spring Boot 3.2     |
| Database   | MySQL/PostgreSQL    |
| ORM        | JPA                 |
| Locking    | Pessimistic Locking |
| Build Tool | Maven/Gradle        |

---

## Author : Krunal Jha
![img.png](img.png)