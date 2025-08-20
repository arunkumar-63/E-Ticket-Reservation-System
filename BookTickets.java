package ETicketReservationSystem;

public class BookTickets extends Ticket {
    public String gender;
    public String coachType;

    public BookTickets(int age, String source, String destination, String passengerName, double price, String gender, String coachType) {
        super(age, source, destination, passengerName, price);
        this.gender = gender;
        this.coachType = coachType;
    }

    public void displayTicket() {
        System.out.println("====================================");
        System.out.println("Ticket ID     : " + getTicketId());
        System.out.println("Name          : " + getPassengerName());
        System.out.println("Age           : " + getAge());
        System.out.println("Gender        : " + gender);
        System.out.println("Coach Type    : " + coachType);
        System.out.println("From          : " + getSource());
        System.out.println("To            : " + getDestination());
        System.out.println("Fare          : ₹" + getPrice());
        System.out.println("====================================");
    }
}
