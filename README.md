# AWS RDS – Spring Boot Integration

A hands-on project demonstrating the integration of a Spring Boot application with Amazon RDS (MySQL), exploring database connectivity, multiple data sources, and primary–read replica architecture.

## Tech Stack

- Java 21
- Spring Boot 4
- Spring JDBC
- MySQL
- Amazon RDS
- Maven

## Features

- Connect Spring Boot with Amazon RDS MySQL.
- Configure primary and read-replica data sources.
- Configure multiple `JdbcTemplate` beans.
- Perform database operations using Spring JDBC.
- Expose REST APIs for student-related operations.

## Project Structure

```text
src/main/java/com/learning/aws_rds/
├── config/
├── controllers/
├── dtos/
├── repository/
└── AwsRdsApplication.java
```

## Configuration

Update `application.properties` with your database connection details.

Keep database passwords and other credentials outside source control using environment variables.

## Learning Objectives

- AWS RDS database connectivity.
- Primary and read-replica database architecture.
- Multiple DataSource configuration in Spring Boot.
- JDBC-based database operations.
