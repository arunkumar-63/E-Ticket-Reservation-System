package ETicketReservationSystem;

public class Ticket {
    private int age;
    private String source;
    private String destination;
    private String passengerName;
    private double price;
    private static int counter = 1001;
    private String ticketId;

    public Ticket(int age, String source, String destination, String passengerName, double price) {
        this.age = age;
        this.source = source;
        this.destination = destination;
        this.passengerName = passengerName;
        this.price = price;
        this.ticketId = "ETKT" + counter++;
    }

    public int getAge() {
    	return age; 
    	}
    public String getSource() {
    	return source; 
    	}
    public String getDestination() {
    	return destination; 
    	}
    public String getPassengerName() {
    	return passengerName; 
    	}
    public double getPrice() {
    	return price; 
    	}
    public String getTicketId() {
    	return ticketId; 
    	}
}
