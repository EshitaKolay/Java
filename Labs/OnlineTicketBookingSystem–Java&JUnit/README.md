# Online Ticket Booking System – Java & JUnit

## Question

# Online Ticket Booking System

## 1. Problem Statement

Develop an **Online Ticket Booking System** using Java and JUnit to manage ticket reservations for different events such as movies, concerts, and travel.

The application should allow users to check ticket availability, book tickets, cancel bookings, and calculate the total ticket price.

You need to implement the functionality and write JUnit test cases to verify that all methods work correctly.

## 2. Functional Requirements

Create a Java class named `TicketBooking` with the following methods:

| Method | Description |
|---|---|
| `checkAvailability()` | Check whether tickets are available. |
| `bookTicket(int quantity)` | Book the requested number of tickets. |
| `cancelTicket(int quantity)` | Cancel previously booked tickets. |
| `calculatePrice(int quantity)` | Calculate the total ticket price. |
| `getAvailableTickets()` | Return the remaining tickets. |

## 3. Business Rules

1. Initially, the system should have 100 available tickets.
2. Each ticket costs ₹250.
3. A user can book a minimum of 1 ticket.
4. A user cannot book more tickets than available.
5. Booking quantity must not be zero or negative.
6. A user cannot cancel more tickets than they have booked.
7. When tickets are cancelled, the available ticket count should increase.
8. If tickets are unavailable, the system should display an appropriate error message.
9. Create the `TicketBooking.java` class.
10. Create the `TicketBookingTest.java` class.
11. Write a minimum of 10 JUnit test cases.
12. Execute all test cases and ensure they pass.

## Topics Covered

- Java Classes and Objects
- Methods and Parameters
- Ticket Booking and Cancellation
- JUnit Framework
- Unit Testing
- Positive and Negative Testing
- Exception Handling
- Test Execution and Validation

## Objective

To implement an Online Ticket Booking System using Java and verify its functionality through JUnit test cases.
