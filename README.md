# FlightReservationSystem

A Spring MVC web application for flight search, booking, admin management, and user dashboards.

## Overview
Features implemented:
- Home page, flight search and listing
- User login and sign-up
- Booking flow (booking form, add passenger, booking confirmation)
- Admin dashboard (add flights, view running flights)
- User dashboard (my bookings, view tickets)
- Global exception handling via `@ControllerAdvice`
- Unit tests for login and sign-up
- Per-date seat availability endpoint and client-side validation

## Project structure (important locations)
- Source: `src/main/java` (controllers, services, DAOs, models)
- Views: `src/main/webapp/WEB-INF/views` (JSP files)
- Queries: `src/main/resources/query.properties`
- Database schema: `src/main/resources/schema.sql`
- Application properties: `src/main/resources/application.properties`
- Unit tests: `src/test/java`
- Static resources: `src/main/webapp/resources`

## Prerequisites
- Java 11+ (set `JAVA_HOME`)
- Maven 3.6+
# Flight Reservation System

A comprehensive Spring MVC-based web application for managing flight reservations, bookings, and ticketing.

## Project Overview

This Flight Reservation System enables users to browse, book, and cancel flight tickets, while administrators can add and manage flights and bookings. Built using Spring MVC, MySQL, and JSP, following best practices for modular and secure application design.

## Features

### User Features
- User registration and login with role-based access (User/Admin)
- Search flights by source and destination
- Book flights with passenger details
- View booking history
- View and cancel individual tickets
- Seat availability management (per-journey-date availability)

### Admin Features
- Add new flights to the system
- View all flights and bookings
- View upcoming and completed journeys
- Manage flight schedules

## Technologies Used

- **Framework**: Spring MVC 5.3.x
- **Database**: MySQL 8.0+
- **ORM/Integration**: Spring JDBC (JdbcTemplate + DAO pattern)
# Flight Reservation System

A comprehensive Spring MVC-based web application for managing flight reservations, bookings, and ticketing.

## Project Overview

This Flight Reservation System enables users to browse, book, and cancel flight tickets, while administrators can add and manage flights and bookings. Built using Spring MVC, MySQL, and JSP.

## Features

### User Features
- User registration and login with role-based access (User/Admin)
- Search flights by source and destination
- Book flights with passenger details
- View booking history
- View and cancel tickets
- Seat availability management (per-journey-date availability)

### Admin Features
- Add new flights to the system
- View all flights and bookings
- View upcoming and completed journeys
- Manage flight schedules

## Technologies Used

- **Framework**: Spring MVC 5.3.39
- **Database**: MySQL 8.0.33
- **ORM/Integration**: Spring JDBC (JdbcTemplate + DAO pattern)
- **UI**: JSP with JSTL and Spring form tags
- **Build Tool**: Maven
- **Validation**: Hibernate Validator (Bean Validation)
- **Logging**: SLF4J / Logback
- **Testing**: JUnit 4, Mockito

## Architecture

- **Presentation Layer**: JSP pages with Spring Forms
- **Business Logic Layer**: Spring Services
- **Data Access Layer**: Spring JDBC with DAO pattern
- **Exception Handling**: Global exception handling with `@ControllerAdvice`

## Prerequisites

- Java 8  — project `pom.xml` is configured for Java 8.
- Apache Maven 3.x
- MySQL 8.0+
- Apache Tomcat 9.0 
- IDE (Eclipse / STS)

## Database Setup

1. Create a MySQL database for the application:

```sql
CREATE DATABASE flight_reservation_db;
```

2. The DAO SQL statements are in `src/main/resources/query.properties` and reflect the expected tables and columns.

3. Update database credentials in `src/main/resources/application.properties` to match your environment. Example keys present in that file:

Default admin credentials used in development (change in production):
- Email: admin@flight.com
- Password: admin123

## Running the Application

1. Deploy the WAR to Tomcat and start the server.
2. Access the application at:

```
http://localhost:8080/FlightReservationSystem/
```

## Important Endpoints

- Home / Search: `/` and `/search`
- Login: `/login`
- Signup: `/signup`
- Booking form UI: `/booking/form`
- Availability API (used by the booking form AJAX):
  - `GET /booking/availability?flightId=<id>&journeyDate=YYYY-MM-DD`
  - Response format (plain text):
    - Success: `OK|<availableSeats>|<totalSeats>`
    - Error: `ERR|<message>`

## Running Tests

Run unit tests with:

```bash
mvn test
```

Unit tests for login and signup are included.

## Project Structure (exact)

```
─FlightReservationSystem
│   ├───.mvn
│   ├───.settings
│   ├───src
│       ├───main
│       │   ├───java
│       │   │   └───com
│       │   │       └───deloitte
│       │   │           └───casestudy
│       │   │               └───springmvc
│       │   │                   ├───config
│       │   │                   ├───controller
│       │   │                   ├───dao
│       │   │                   │   └───impl
│       │   │                   ├───dto
│       │   │                   ├───exception
│       │   │                   ├───migration
│       │   │                   ├───model
│       │   │                   └───service
│       │   │                       └───impl
│       │   ├───resources
│       │   └───webapp
│       │       ├───resources
│       │       │   └───css
│       │       └───WEB-INF
│       │           └───views
│       │               └───common
│       └───test
│           ├───java
│           │   └───com
│           │       └───deloitte
│           │           └───casestudy
│           │               └───springmvc
│           │                   └───test
│           └───resources
│   
Additional workspace items:
- Servers/ (Tomcat server config used by IDE)
```

## Future Enhancements

- Payment gateway integration
- email notifications 
- PDF ticketing

## Contributors

Vaibhav Mudgal

## License

This project is developed as part of a Spring MVC case-study assignment.
