# 🚗 Car Dealership REST API

A RESTful API developed using Java, Spring Boot, Spring Data JPA, and MySQL to manage dealerships and vehicle inventory.

**Year Up United — Workbook 9w: Car Dealership API Workshop**

## Technologies Used

- Java & Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Insomnia
- Git & GitHub

## Features

- Vehicle and dealership CRUD operations
- MySQL database integration
- Layered architecture
- HTTP response status handling

## API Endpoints

**Base URL:** `http://localhost:8087`

| Method | Vehicles | Dealerships |
|---|---|---|
| GET | `/api/vehicles` | `/api/dealerships` |
| GET | `/api/vehicles/{vin}` | `/api/dealerships/{dealershipId}` |
| POST | `/api/vehicles` | `/api/dealerships` |
| PUT | `/api/vehicles/{vin}` | `/api/dealerships/{dealershipId}` |
| DELETE | `/api/vehicles/{vin}` | `/api/dealerships/{dealershipId}` |

## Application Architecture

```text
Controller → Service → Repository → MySQL
```

## Screenshots

### All Vehicles in the Database

![Vehicle Database](screenshots/all-vehicles-database.png)

### Successfully Adding a Vehicle

![Add Vehicle](screenshots/add-vehicle-insomnia.png)

## Interesting Piece of Code

```java
return dealershipService.getDealershipsById(dealershipId)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
```

This code uses Java's `Optional` to return either `200 OK` or `404 Not Found` without manually checking for null values, making the code cleaner and more readable.

## API Testing

The Insomnia JSON collection contains 10 CRUD requests for testing vehicle and dealership endpoints.

## Remaining Enhancement

- Implement the required vehicle search filters.

## Author

**Shiwlaraz Das**

Year Up United | Application Development
