# Enterprise Application Development - Lab 9: Microservices

Two decoupled Spring Boot microservices that interact with each other over HTTP using Spring Framework's modern **RestClient**:

- **Customer Service** (`customer-service/`): Runs on **Port 8080**, backed by **MongoDB**.
- **Order Service** (`order-service/`): Runs on **Port 8081**, backed by **MySQL + Spring Data JPA**, and communicates with Customer Service via **RestClient** in a one-to-one setup (one order per customer).

---

## Architecture Overview

```
                                      +------------------------------------+
                                      |         Customer Service           |
                                      |            (Port 8080)             |
                                      |                                    |
                                      |  GET/POST/DELETE /customers        |
                                      +-----------------+------------------+
                                                        ^
                                                        |  HTTP RestClient
                                                        |  (GET /customers/{id})
                                                        |
+------------------------------------+       +----------+-------------------------+
|              Client                | ----> |           Order Service            |
|       (Postman / Web App)          |       |            (Port 8081)             |
|                                    |       |                                    |
|                                    | ----> |  GET/POST/DELETE /orders           |
+------------------------------------+       +-----------------+------------------+
                                                               |
                                                               v
                                                    +--------------------+
                                                    |       MySQL        |
                                                    |     (order_db)     |
                                                    +--------------------+
```

---

## 1. Customer Service (`customer-service`)

- **Port**: `8080`
- **Database**: MongoDB (`customer_db`)
- **Model**: `Customer` (`id`, `name`, `email`)

### REST Endpoints
| Method | Endpoint | Description | Status Code |
|---|---|---|---|
| `POST` | `/customers` | Create a new customer | `201 Created` |
| `GET` | `/customers` | List all customers | `200 OK` |
| `GET` | `/customers/{id}` | Get customer by MongoDB ID | `200 OK` / `404 Not Found` |
| `DELETE` | `/customers/{id}` | Delete customer by ID | `204 No Content` |

---

## 2. Order Service (`order-service`)

- **Port**: `8081`
- **Database**: MySQL (`order_db`)
- **Relationship**: 1-to-1 setup (`customerId` is marked `@Column(unique = true)`)
- **Inter-service Client**: Spring `RestClient` pointing to `http://localhost:8080`

### REST Endpoints
| Method | Endpoint | Description | Status Code |
|---|---|---|---|
| `POST` | `/orders` | Create an order (validates customer exists via RestClient & enforces 1-to-1) | `201 Created` |
| `GET` | `/orders` | List all orders with enriched customer details | `200 OK` |
| `GET` | `/orders/{id}` | Get order by ID with enriched customer details from Customer Service | `200 OK` / `404 Not Found` |
| `GET` | `/orders/customer/{customerId}` | Inquire what a specific customer ordered (or who owns an order) | `200 OK` / `404 Not Found` |
| `DELETE` | `/orders/{id}` | Delete order by ID | `204 No Content` |

---

## 3. Pulling Configuration Settings from GitHub

Configurations are maintained in the GitHub repository branch `lab_9`.
To pull or refresh `application.properties` directly from GitHub into both services, run:

```powershell
.\pull-config.ps1
```

Or target a specific branch/commit:
```powershell
.\pull-config.ps1 -RepoUrl "https://raw.githubusercontent.com/AAU-CTBE-SiTE/EAD-Edlawit-Sewasew-UGR-5208-16/lab_9"
```

---

## 4. How to Run the Services

### Prerequisites
1. **Java 21** or newer.
2. **MongoDB** running on default port `27017`.
3. **MySQL** running on default port `3306` (database `order_db` will be automatically created if it doesn't exist).

### Running Customer Service
Open a terminal in the `customer-service` directory:
```powershell
cd customer-service
mvn spring-boot:run
```
*(Runs on http://localhost:8080)*

### Running Order Service
Open a separate terminal in the `order-service` directory:
```powershell
cd order-service
mvn spring-boot:run
```
*(Runs on http://localhost:8081)*

---

## 5. Testing with Postman

Import the provided file `Lab9_Postman_Collection.json` into Postman. It contains 10 organized test requests:

1. **Create Customer**: `POST http://localhost:8080/customers`
   ```json
   {
     "name": "Alice Smith",
     "email": "alice.smith@example.com"
   }
   ```
   *Note the returned `id` (e.g. `65f8a1...`).*

2. **List Customers**: `GET http://localhost:8080/customers`

3. **Get Customer by ID**: `GET http://localhost:8080/customers/{id}`

4. **Create Order**: `POST http://localhost:8081/orders`
   ```json
   {
     "customerId": "<PASTE_CUSTOMER_ID_HERE>",
     "productName": "MacBook Pro M3",
     "quantity": 1,
     "price": 1999.99
   }
   ```

5. **Test 1-to-1 Enforcement**: Send the same request again for the same `customerId`.
   *Response*: `400 Bad Request` - `"An order already exists for customer ID: ..."`

6. **Get Order (Enriched)**: `GET http://localhost:8081/orders/1`
   *Response*: Order details along with the full `customer` object dynamically fetched from Customer Service over `RestClient`.

7. **Query by Customer**: `GET http://localhost:8081/orders/customer/<customerId>`
   *Answers*: What did this customer order?
