# First-Java-CRUD-REST

**Student ID:** 73484

Spring Boot + Vaadin CRUD application for customers, extended with a REST API (JSON).
The Vaadin GUI (http://localhost:8080) and the REST API use the same `CustomerRepository`, so they share the same data.

## Run
Requirements: JDK (version set in `pom.xml`), no separate Maven install needed.

    ./mvnw spring-boot:run        # Windows: mvnw.cmd spring-boot:run

App: http://localhost:8080  (GUI)  |  API base: http://localhost:8080/api

## Endpoints
| Method | Endpoint | Description | Status codes |
|---|---|---|---|
| GET | /api/customers | All customers | 200 |
| GET | /api/customers/{id} | Customer by ID | 200, 404 |
| POST | /api/customers | Create customer | 201, 400 |
| PUT | /api/customers/{id} | Update customer | 200, 400, 404 |
| DELETE | /api/customers/{id} | Delete customer | 204, 404 |
| GET | /api/customers?name=John | Filter by first or last name | 200 |
| GET | /api/info | studentId, applicationName, version | 200 |
| GET | /api/customers/statistics | totalCustomers, contributorStudentId | 200 |

## Example requests
    curl http://localhost:8080/api/info
    curl http://localhost:8080/api/customers
    curl "http://localhost:8080/api/customers?name=Bauer"
    curl -X POST http://localhost:8080/api/customers -H "Content-Type: application/json" -d '{"firstName":"John","lastName":"Smith"}'
    curl -X PUT http://localhost:8080/api/customers/1 -H "Content-Type: application/json" -d '{"firstName":"Jack","lastName":"Updated"}'
    curl -X DELETE http://localhost:8080/api/customers/1
    curl http://localhost:8080/api/customers/9999        # 404
    curl http://localhost:8080/api/customers/statistics

More ready-made requests are in `requests.http` (IntelliJ HTTP Client).

## Screenshots
See the `doc/` directory.

## Pull Requests
- Partner's PR (statistics endpoint in this repo): https://github.com/vistula-team-project-73484/First-Java-CRUD-REST/pull/2
- My PR (statistics endpoint in partner's repo): https://github.com/vistula-team-project-73176/First-Java-CRUD-REST/pull/1
