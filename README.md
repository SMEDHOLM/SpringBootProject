# Spring Boot Blog

A simple blog application built with Spring Boot, Thymeleaf, and MongoDB. It provides pages for viewing blog posts and CRUD operations for managing posts.

## Features

- View recent posts on the home page
- Browse all blog posts
- Add a new post
- View a post and increment its view count
- Edit or delete an existing post
- Add tags and an image URL to each post
- Spring Boot Actuator support

## Technology Stack

- Java 25
- Spring Boot 4.1.2
- Spring Web
- Thymeleaf
- Spring Data MongoDB
- Maven

## Requirements

- JDK 25
- Maven 3.9+ or the included Maven Wrapper
- A MongoDB database

## MongoDB Configuration

The application settings are located in `src/main/resources/application.properties`:

```properties
server.port=8082
spring.mongodb.uri=${MONGODB_URI:mongodb://localhost:27017}
spring.mongodb.database=${MONGODB_DATABASE:springboot}
```

Set the MongoDB connection details through environment variables. Do not commit database credentials to source control.

On Windows PowerShell:

```powershell
$env:MONGODB_URI="mongodb://localhost:27017"
$env:MONGODB_DATABASE="springboot"
```

## Running the Application

On Windows, run:

```powershell
.\mvnw.cmd spring-boot:run
```

Alternatively, build and run the generated JAR:

```powershell
.\mvnw.cmd clean package
java -jar target\SpringBootProject-0.0.1-SNAPSHOT.jar
```

After startup, open:

`http://localhost:8082`

## Available Pages

| Path | Description |
| --- | --- |
| `/` | Home page with the latest posts |
| `/blog` | All blog posts |
| `/blog/add` | Create a post |
| `/blog/{id}` | View a post |
| `/blog/{id}/edit` | Edit a post |

Deleting a post is handled by a `POST` request to `/blog/{id}/delete`.

## Running Tests

```powershell
.\mvnw.cmd test
```
