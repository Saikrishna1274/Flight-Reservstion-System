# Flight Reservation System (Console-based)

## Overview
A simple in-memory Flight Reservation System in pure Java. Supports:
- Searching flights by destination and date
- Booking seats on available flights (prevents overbooking)
- Viewing customer reservations

This project is a console-based demonstration and is meant for assessment purposes.

## Project Structure
- `src/main/java/com/example/flight/model/Flight.java` — Flight model
- `src/main/java/com/example/flight/model/Reservation.java` — Reservation model
- `src/main/java/com/example/flight/service/FlightService.java` — Business logic
- `src/main/java/com/example/flight/Main.java` — Console UI (entry point)
- `src/test/java/.../FlightServiceTest.java` — JUnit 5 tests

## Requirements
- Java 11+ (Java 8 also works, but code uses java.time which is available since Java 8)
- Maven or Gradle (instructions below use Maven as example)

## Build & Run (Maven)
1. Compile:
Run with:
mvn compile
mvn test
mvn exec:java -Dexec.mainClass="com.example.flight.Main"
