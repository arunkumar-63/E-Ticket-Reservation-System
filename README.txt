# E-Ticket Reservation System

This is a simple Java console application for booking bus and train tickets. It supports user ticket booking and an admin panel for viewing all bookings.

## Features

- Book Bus Tickets (General, Semi-Sleeper, AC Sleeper)
- Book Train Tickets (Sleeper Class, 3AC, 2AC)
- Free tickets for female passengers and children below age 5 in General class (Karnataka only)
- Admin panel to view all bookings, bus bookings, and train bookings
- Displays seat layout and prevents double booking

## Project Structure

```
AdminPanel.java
BookingManager.java
BookingRecord.java
BookTickets.java
Bus.java
Main.java
Ticket.java
Train.java
User.java
```

## How to Run

1. Compile all `.java` files in the `ETicketReservationSystem` package.
2. Run `Main.java` to start the application.

Example (from project root):

```sh
javac ETicketReservationSystem/*.java
java ETicketReservationSystem.Main
```

## Admin Login

- **Username:** arun
- **Password:** 1234

## Usage

- Follow on-screen prompts to book tickets.
- Admins can log in to view all bookings.

## Authors

- Developed by Arunkumar R.

## License

This project is for educational