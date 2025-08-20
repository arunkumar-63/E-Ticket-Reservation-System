  package ETicketReservationSystem;

import java.util.Scanner;

public class Bus extends User {
    Scanner sc = new Scanner(System.in);

   static boolean[] generalSeats = new boolean[20];
    static boolean[] semiSleeperSeats = new boolean[15];
    static boolean[] acSleeperSeats = new boolean[10];
    static boolean[] selectedSeats = null;

    public void BookTickets() {
        System.out.println("\nYou selected Bus Ticket Booking");
        System.out.println("Bus Name: SJICT Travels");
        System.out.println("Departure Time: 08:00 AM");
        System.out.println("Arrival Time: 12:00 PM");

        String name;
        while (true) {
            System.out.print("Enter your name: ");
            name = sc.nextLine();
            if (name.matches("[a-zA-Z ]+")) break;
            System.out.println("Invalid name. Only alphabets and spaces are allowed.");
        }

        int age;
        while (true) {
            System.out.print("Enter your age: ");
            age = Integer.parseInt(sc.nextLine());
            if (age > 0) break;
            System.out.println("Enter valid age.");
        }

        String gender;
        while (true) {
            System.out.print("Enter your gender (M/F): ");
            gender = sc.nextLine().trim().toUpperCase();
            if (gender.equals("M") || gender.equals("F")) break;
            System.out.println("Enter valid gender (M or F).");
        }
        String state;
        while(true) {
        System.out.println("Enter State you belong : ");
        state=sc.nextLine().toUpperCase();
        if (state.matches("[a-zA-Z ]+")) break;
        System.out.println("Invalid state. Only alphabets and spaces are allowed.");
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

        int seatChoice;
        int price = 0;
        String seatType = "";
       

        System.out.println("Choose seat type:");
        System.out.println("1. General - ₹200");
        System.out.println("2. Semi-Sleeper - ₹300");
        System.out.println("3. AC Sleeper - ₹500");
        System.out.println("Ticket is free for female passengers and children below age 5 in General class");

        seatChoice = sc.nextInt();
        sc.nextLine();

        switch (seatChoice) {
            case 1:
                seatType = "General";
                selectedSeats = generalSeats;
                price = 200;
                if ((gender.equals("F") || age <= 5) && state.equals("KARNATAKA")) 
                	price = 0;
                break;
            case 2:
                seatType = "Semi-Sleeper";
                selectedSeats = semiSleeperSeats;
                price = 300;
                break;
            case 3:
                seatType = "AC Sleeper";
                selectedSeats = acSleeperSeats;
                price = 500;
                break;
            default:
                System.out.println("Invalid choice.");
                return;
        }

        System.out.println("\nSeat Layout (O = Available, X = Booked):");
       
		for (int i = 0; i < selectedSeats.length; i++) {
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

        BookTickets ticket = new BookTickets(age, source, destination, name, price, gender, seatType);
        BookingRecord record = new BookingRecord(ticket);
        BookingRecord.addBooking(record);
        BookingManager manage = new BookingManager();
        manage.addBooking(record);

        System.out.println("\n Bus Ticket Booked Successfully!");
        ticket.displayTicket();
    }

   
}
