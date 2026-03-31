# Inventory Management System (Microservices + Angular)

## Overview

This project is a **full-stack inventory management system** built using a **microservices architecture** with Spring Boot on the backend and Angular on the frontend.

It demonstrates:

* Service discovery using Eureka
* API Gateway routing
* Independent microservices
* REST-based communication
* Angular standalone UI consuming APIs

This is designed as a **resume-ready project** to showcase real-world backend + frontend integration.

---

## Tech Stack

### Backend

* Java 17
* Spring Boot
* Spring Cloud (Eureka, Gateway)
* Maven

### Frontend

* Angular (Standalone Components)
* RxJS
* TypeScript
* HTML / SCSS

---

## Architecture

Client (Angular UI)
→ API Gateway
→ Microservices (via Eureka Service Registry)

### Services

* **Service Registry** → Eureka Server (service discovery)
* **API Gateway** → Routes requests to services
* **Product Service** → Manages product details
* **Inventory Service** → Manages stock & low stock alerts

---

## Features

### Product Management

* Create new products
* View all products
* Fields:

  * SKU
  * Name
  * Category
  * Price
  * Reorder Level

### Inventory Management

* Add stock
* Reserve stock (simulate orders)
* Automatically track low stock

### Dashboard

* Displays **low stock alerts**
* Shows items where:

  ```
  quantity < reorderLevel
  ```

---

## Project Structure

```
inventory-system/
│
├── service-registry/        # Eureka Server
├── api-gateway/             # API Gateway
├── product-service/         # Product microservice
├── inventory-service/       # Inventory microservice
│
└── frontend/inventory-ui/   # Angular app
```

---

## How to Run the Project

### Step 1: Start Backend Services

Run each service in this order:

1. **Service Registry (Eureka)**
Runs on:

```
http://localhost:8761
```

---

2. **API Gateway**
Runs on:

```
http://localhost:8080
```

---

3. **Product Service**
---

4. **Inventory Service**
---

### Step 2: Run Frontend (Angular)

```
cd frontend/inventory-ui
npm install
npm start
```

App runs on:

```
http://localhost:4200
```

---

## API Endpoints (via Gateway)

### Products

```
GET    /api/products
POST   /api/products
```

### Inventory

```
POST   /api/inventory/add
POST   /api/inventory/reserve
GET    /api/inventory/low-stock
```

Example:

```
http://localhost:8080/api/inventory/low-stock
```

---

## Demo Flow

1. Create a product with reorder level (e.g., 5)
2. Add stock (e.g., 10)
3. Reserve stock (e.g., 8)
4. When quantity drops below reorder level → appears in dashboard

---

## Sample Response

```
[
  {
    "sku": "SKU-1001",
    "quantity": 2,
    "reorderLevel": 5
  }
]
```

---

## Important Notes

* Ensure all services are registered in Eureka before testing APIs
* API Gateway must be running for frontend to work
* Angular uses **Zone.js (default change detection)** for UI updates
* Backend services communicate via service discovery (no hardcoded URLs)

---

## Troubleshooting

### Issue: Data not showing in UI

* Check browser console logs
* Verify API Gateway is running
* Confirm API URL in Angular config

---

### Issue: "Loading..." not stopping

* Ensure `finalize()` is used in Angular HTTP calls

---

### Issue: Services not registering

* Verify Eureka server is running first
* Check application.yml for correct service name

---

## Future Enhancements

* Add authentication (JWT)
* Add order service
* Add notifications for low stock
* Add Docker support (docker-compose)
* Add database (PostgreSQL / MySQL)

---

## Author

Harsha Vardhan G
Full Stack Developer (Java + Angular)

---
