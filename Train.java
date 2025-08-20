package ETicketReservationSystem;

import java.util.Scanner;

public class Train extends User {
    Scanner sc = new Scanner(System.in);

   static boolean[] sleeperSeats = new boolean[25];
   static boolean[] ac3Seats = new boolean[20];
   static boolean[] ac2Seats = new boolean[10];

    public void BookTickets() {
        System.out.println("\nYou selected Train Ticket Booking");
        System.out.println("Train Name: SJCIT Express");
        System.out.println("Departure Time: 06:30 AM");
        System.out.println("Arrival Time: 01:30 PM");

        String name;
        while (true) {
            System.out.print("Enter your name: ");
            name = sc.nextLine();
            if (name.matches("[a-zA-Z ]+")) break;
            System.out.println("Invalid name. Only alphabets and spaces allowed.");
        }

        int age;
        while (true) {
            System.out.print("Enter your age: ");
            try {
                age = Integer.parseInt(sc.nextLine());
                if (age > 0) break;
            } catch (NumberFormatException e) {}
            System.out.println("Enter valid age.");
        }

        String gender;
        while (true) {
            System.out.print("Enter your gender (M/F): ");
            gender = sc.nextLine().trim().toUpperCase();
            if (gender.equals("M") || gender.equals("F")) break;
            System.out.println("Enter valid gender (M or F).");
        }

//        String number;
//        while (true) {
//            System.out.print("Enter your mobile number: ");
//            number = sc.nextLine();
//            if (number.matches("\\d{10}")) break;
//            System.out.println("Enter valid 10-digit number.");
//        }

        System.out.print("Enter source station: ");
        String source = sc.nextLine();

        System.out.print("Enter destination station: ");
        String destination = sc.nextLine();

        int coachChoice;
        int price = 0;
        String coachType = "";
        boolean[] selectedSeats = null;

        System.out.println("Choose coach type:");
        System.out.println("1. Sleeper Class - ₹250");
        System.out.println("2. 3AC - ₹500");
        System.out.println("3. 2AC - ₹800");

        coachChoice = sc.nextInt();
        sc.nextLine();

        switch (coachChoice) {
            case 1:
                coachType = "Sleeper Class";
                price = 250;
                selectedSeats = sleeperSeats;
                break;
            case 2:
                coachType = "3AC";
                price = 500;
                selectedSeats = ac3Seats;
                break;
            case 3:
                coachType = "2AC";
                price = 800;
                selectedSeats = ac2Seats;
                break;
            default:
                System.out.println("Invalid coach choice. Booking cancelled.");
                return;
        }

        System.out.println("\nSeat Layout (O = Available, X = Booked):");
        for (int i = 0; i < selectedSeats .length; i++) {
            System.out.print(selectedSeats[i] ? "X " : "O ");
            if ((i + 1) % 4 == 0) System.out.println();
        }
        System.out.println();
        
        System.out.print("Enter seat number to book (1 to " + selectedSeats.length + "): ");
        int seatNumber = sc.nextInt();
        sc.nextLine();

        if (seatNumber < 1 || seatNumber > selectedSeats.length || selectedSeats[seatNumber - 1]) {
            System.out.println("Invalid or already booked seat.");
            return;
        }

        selectedSeats[seatNumber - 1] = true;
        System.out.println("Seat " + seatNumber + " booked successfully.");

        BookTickets ticket = new BookTickets(age, source, destination, name, price, gender, coachType);
        BookingRecord record = new BookingRecord(ticket);
        BookingRecord.addBooking(record);
        BookingManager manage = new BookingManager();
        manage.addBooking(record);

        System.out.println("\n Train Ticket Booked Successfully!");
        ticket.displayTicket();
    }
}
