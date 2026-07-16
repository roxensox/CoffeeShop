# CoffeeShop Menu and Ordering System

This project is an in-progress menu and ordering system for nutrition-focused coffee shops with complex menu items. The back end will store ingredient and nutritional information and have admin activities exposed at authenticated endpoints, while customer-facing activities will be left unauthenticated at the root of the project. The Angular front end provides a lightweight interface for exercising the API while the main development focus stays on the Spring Boot backend.

## Current State

The project currently supports creating and listing beverages and ingredients through a Spring Boot REST API, with local H2 persistence and a basic Angular interface for exercising the endpoints.

## Tech Stack

### Back End
- Java
- Spring Boot

### Database
- H2 for local development
- MySQL planned for production-style persistence

### Front End
- Angular

### Testing
- JUnit
- JaCoCo

## Milestones

- [x] Create beverage and ingredient models
- [x] Expose create/list endpoints for beverages and ingredients
- [x] Create a web UI to access API data
- [x] Wire in local H2 persistence
- [ ] Associate ingredients with beverages
- [ ] Calculate nutritional values from ingredient data
- [ ] Migrate persistence from H2 to MySQL
