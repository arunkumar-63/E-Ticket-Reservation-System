package ETicketReservationSystem;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class BookingRecord {
    private BookTickets ticket;
    private LocalDateTime bookingTime;
    private static List<BookingRecord> bookings = new ArrayList<>();

    public BookingRecord(BookTickets ticket) {
        this.ticket = ticket;
        this.bookingTime = LocalDateTime.now();
    }

    public static void addBooking(BookingRecord record) {
        bookings.add(record);
    }

    public static void displayBookedBusSeats() {
        System.out.println("\n===== Booked Bus Seats =====");
        boolean found = false;
        for (BookingRecord record : bookings) {
            if (record.ticket.coachType.equals("General") ||
                record.ticket.coachType.equals("Semi-Sleeper") ||
                record.ticket.coachType.equals("AC Sleeper")) {
                System.out.println(record);
                found = true;
            }
        }
        if (!found) System.out.println("No bus bookings found.");
    }

    public static void displayBookedTrainSeats() {
        System.out.println("\n===== Booked Train Seats =====");
        boolean found = false;
        for (BookingRecord record : bookings) {
            if (record.ticket.coachType.equals("Sleeper Class") ||
                record.ticket.coachType.equals("3AC") ||
                record.ticket.coachType.equals("2AC")) {
                System.out.println(record);
                found = true;
            }
        }
        if (!found) System.out.println("No train bookings found.");
    }

    @Override
    public String toString() {
        return "----------------------------------------\n" +
                "Ticket ID     : " + ticket.getTicketId() + "\n" +
                "Name          : " + ticket.getPassengerName() + "\n" +
                "Age           : " + ticket.getAge() + "\n" +
                "Gender        : " + ticket.gender + "\n" +
                "Coach/Seat    : " + ticket.coachType + "\n" +
                "From          : " + ticket.getSource() + "\n" +
                "To            : " + ticket.getDestination() + "\n" +
                "Fare          : ₹" + ticket.getPrice() + "\n" +
                "Booked At     : " + bookingTime + "\n" +
                "----------------------------------------";
    }
}
