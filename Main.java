package ETicketReservationSystem;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        User user;
        int choice;

        while (true) {
            System.out.println("\n===== E-Ticket Reservation System =====");
            System.out.println("1. Book Bus Ticket");
            System.out.println("2. Book Train Ticket");
            System.out.println("3. Admin Login");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
    
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    user = new Bus();
                    user.BookTickets();
                    break;

                case 2:
                    user = new Train();
                    user.BookTickets();
                    break;

                case 3:
                    if (AdminPanel.loginAsAdmin()) {
                        showAdminMenu();
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using the system. Goodbye!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    public static void showAdminMenu() {
    	Scanner sc = new Scanner(System.in);
        int adminChoice;
        while (true) {
            System.out.println("\n===== Admin Panel =====");
            System.out.println("1. View All Bookings");
            System.out.println("2. View Bus Bookings");
            System.out.println("3. View Train Bookings");
            System.out.println("4. Logout");
            System.out.print("Enter your choice: ");

                adminChoice = Integer.parseInt(sc.nextLine());
            

            switch (adminChoice) {
                case 1:
                    BookingManager.displayAllBookings();
                    break;
                case 2:
                    BookingRecord.displayBookedBusSeats();
                    break;
                case 3:
                    BookingRecord.displayBookedTrainSeats();
                    break;
                case 4:
                    System.out.println("Logging out...");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
