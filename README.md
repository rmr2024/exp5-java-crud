# Student Records CRUD Application

A Java console application that connects to a MySQL database through JDBC and performs create, read, update and delete operations on student records from an interactive menu.

## Features

- Menu-driven console interface.
- Create, list, update and delete student records.
- Parameterized SQL statements through JDBC `PreparedStatement`.
- Connection handled with try-with-resources.

## Technology

Java, JDBC, MySQL Connector/J

## Prerequisites

JDK 17 or later and a running MySQL server with an `ebookdb` database containing a `students` table

## Getting started

1. Update the JDBC URL, username and password in `src/Main.java`.
2. Download the [MySQL Connector/J](https://dev.mysql.com/downloads/connector/j/) JAR and compile and run (on Windows, use `;` instead of `:` in the class path):

   ```bash
   javac -d out src/Main.java
   java -cp out:mysql-connector-j.jar com.example.Main
   ```

## Project structure

| Path | Description |
|---|---|
| `src/Main.java` | Database connection and CRUD menu |
| `pom.xml` | Maven descriptor declaring the MySQL driver dependency |

## Context

Experiment 5 of the web technologies laboratory course.
