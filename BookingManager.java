package ETicketReservationSystem;

import java.util.List;
import java.util.ArrayList;

public class BookingManager {
    private static List<BookingRecord> bookings = new ArrayList<>();

    public static void addBooking(BookingRecord record) {
        bookings.add(record);
    }

    public static void displayAllBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        System.out.println("\n===== All Bookings =====");
        for (BookingRecord record : bookings) {
            System.out.println(record);
        }
    }
}
