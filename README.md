# Cross-Application REST API

- **Student ID:** 73484
- **Partner's student ID:** 73176
- **Deployed application:** https://cross-application-rest-api-ti3j.onrender.com
- **Partner's deployed application:** https://cross-app-73176.onrender.com
- **Partner's GitHub repository:** [PARTNER_REPO_URL](https://github.com/vistula-team-project-73176/Cross-Application-REST-API)

## Description
A product management application built with Java, Spring Boot and Vaadin. It provides create, read, update and delete operations for its own products, stored in a Neon PostgreSQL database, and exposes them through a REST API. Its backend also retrieves the partner's products through their REST API and shows them separately as "External supplier products". If the partner API is unavailable, local features keep working.

## REST API
Base URL: `https://cross-application-rest-api-ti3j.onrender.com`

| Method | Path | Description | Status |
|---|---|---|---|
| GET | `/api/products` | List products | 200 |
| GET | `/api/products/{id}` | Get one product | 200, 404 |
| POST | `/api/products` | Create product | 201, 400 |
| PUT | `/api/products/{id}` | Update product | 200, 400, 404 |
| DELETE | `/api/products/{id}` | Delete product | 204, 404 |

Example request:
```http
POST /api/products
Content-Type: application/json

{"name":"Mouse","description":"Wireless, white","price":19.99,"stock":15}
```

Response (`201 Created`):
```json
{"id":3,"name":"Mouse","description":"Wireless, white","price":19.99,"stock":15}
```

`GET /api/products` response:
```json
[{"id":1,"name":"Wireless Headphones","description":"Bluetooth, black","price":49.99,"stock":20}]
```

## Architecture
```mermaid
flowchart LR
  U[Browser] --> A[Application 73484]
  A --> DA[(Neon PostgreSQL)]
  B[Application 73176] --> DB[(Partner database)]
  A -- GET /api/products --> B
  B -- GET /api/products --> A
```

## Run locally
Requires JDK 21 or newer, matching the version in `pom.xml`.

```powershell
git clone https://github.com/vistula-team-project-73484/Cross-Application-REST-API
cd Cross-Application-REST-API
$env:PARTNER_API_URL="https://cross-app-73176.onrender.com"
.\mvnw.cmd spring-boot:run
```

Open http://localhost:8080. Without `DB_URL`, the app uses a local H2 database.

## Screenshots
### Local and external products
![Main page](doc/main.png)

### REST API response
![API](doc/api.png)

### Partner API unavailable
![Unavailable](doc/unavailable.png)