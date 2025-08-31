# Spring Boot CRUD REST API

This is a simple REST API built with Spring Boot for managing apps.

## What it does

- Create new apps
- View all apps
- View one app by ID
- Update apps
- Delete apps
- Add fake data to test

## Technologies Used

- Java
- Spring Boot
- Maven
- Database (JPA)

## How to Run

1. Download the project
2. Open in your IDE
3. Run `mvn spring-boot:run`
4. Open browser to http://localhost:8080

## API Endpoints

- POST /api/apps - Add new app
- GET /api/apps - Get all apps
- GET /api/apps/{id} - Get one app
- PUT /api/apps/{id} - Update app
- DELETE /api/apps/{id} - Delete app
- POST /api/apps/populate - Add test data

## Example

To create an app, send POST request to /api/apps with:
```json
{
  "author": "Your Name",
  "name": "App Name",
  "version": "1.0"
}
```

That's it! Simple CRUD operations for apps.
