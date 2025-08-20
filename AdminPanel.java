package ETicketReservationSystem;

import java.util.Scanner;

public class AdminPanel {
    private static final String ADMIN_USERNAME = "arun";
    private static final String ADMIN_PASSWORD = "1234";
    
    public static boolean loginAsAdmin() {
    	Scanner sc=new Scanner(System.in);
        System.out.print("Enter Admin ID : ");
        String username = sc.nextLine();
        System.out.print("Enter Password : ");
        String password = sc.nextLine();

        if (username.equals(ADMIN_USERNAME) && password.equals(ADMIN_PASSWORD)) {
            System.out.println("Login successful.");
            return true;
        } else {
            System.err.println("Invalid credentials.");
            return false;
        }
    }
}
