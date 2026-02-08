# Project Overview

This project is a Cinema Ticketing REST API built with Spring Boot, JDBC, and PostgreSQL.
It allows users to manage movies and sell tickets. The system is structured according to
SOLID principles, uses design patterns and demonstrates
Component Principles (REP, CCP, CRP) in its architecture.


## REST API Documentation

Movie Endpoints
POST /api/movies – create a new movie
Request body example:
{
"title": "The Housemaid",
"duration": 131,
"genre": "thriller"
}
Response: Created Movie JSON
GET /api/movies/{id} – get a movie by its ID
Response: Movie JSON
GET /api/movies – get all movies
Response: List of Movies JSON
DELETE /api/movies/{id} – delete a movie by its ID
Response: void


Ticket Endpoints
POST /api/tickets – sell a ticket
Request body example:
{
"sessionId": 1,
"seatNumber": 6,
"customerName": "Anvar",
"type": "STUDENT"
}
Response: Created Ticket JSON
GET /api/tickets – get all tickets
Response: List of Tickets JSON


Sample JSON Requests

POST /api/movies
{
"title": "The Housemaid",
"duration": 131,
"genre": "thriller"
}

POST /api/tickets
{
"sessionId": 1,
"seatNumber": 6,
"customerName": "Anvar",
"type": "STUDENT"
}


Sample Response

{
"id": 1,
"sessionId": 1,
"seatNumber": 6,
"customerName": "Anvar",
"price": 1800
}

Some screenshots with results in screenshot directory. 


## Design Patterns Section

Singleton: DatabaseManager – ensures a single shared database connection throughout the application.
Factory: TicketFactory – creates tickets of different types (StudentTicket, RegularTicket) through a single interface.
Builder: MovieBuilder – builds complex Movie objects with optional parameters using fluent method calls.


## Component Principles Section

REP: Utility classes (SortingUtils, ReflectionUtils) and design patterns are reusable modules.
CCP: All ticket classes (Ticket, StudentTicket, RegularTicket) are grouped together because they change together.
CRP: Modules such as MovieRepository and TicketRepository are independent; no module is forced to depend on unused classes.


## SOLID & OOP Summary

MovieService and TicketService each have a single responsibility.
Ticket system can be extended with new ticket types without modifying existing code.
Subclasses StudentTicket and RegularTicket can replace base Ticket objects without breaking functionality.
Interfaces PricedItem and Validatable separate distinct behaviors.
Services depend on abstractions (CrudRepository, BaseService) rather than concrete implementations.

OOP Features: inheritance, interfaces, polymorphism (calculatePrice()), encapsulation, and abstraction


## Database Schema

CREATE TABLE movies (
id SERIAL PRIMARY KEY,
title VARCHAR(100) NOT NULL,
duration INT NOT NULL,
genre VARCHAR(50)
);

CREATE TABLE halls (
id SERIAL PRIMARY KEY,
name VARCHAR(50) NOT NULL,
capacity INT NOT NULL
);

CREATE TABLE sessions (
id SERIAL PRIMARY KEY,
movie_id INT REFERENCES movies(id),
hall_id INT REFERENCES halls(id)
);

CREATE TABLE tickets (
id SERIAL PRIMARY KEY,
session_id INT REFERENCES sessions(id),
seat_number INT NOT NULL,
customer_name VARCHAR(100),
price NUMERIC(10,2),
ticket_type VARCHAR(20) NOT NULL
);


## System Architecture Diagram
in screenshots.


## Instructions to Run the Spring Boot Application

1)Install PostgreSQL and create the database cinema.
2)Create tables movies, tickets, sessions, halls according to the schema above.
3)Update application.properties with correct database URL, username, and password.
4)Run the application:
mvn spring-boot:run
or run from IntelliJ.
5)Test REST API endpoints via Postman.


## Reflection Section
During this project, I learned organizing code according to component principles and
maintaining SOLID architecture. 
It was challenging to understand principles.
Project shows the combination of OOP, JDBC, Spring Boot, and design patterns in a complete backend system.
