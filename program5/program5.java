import java.util.InputMismatchException;
import java.util.Scanner;

// Custom Exception for already booked seats
class SeatAlreadyBookedException extends Exception {
    public SeatAlreadyBookedException(String message) {
        super(message);
    }
}

// Reservation class
class Reservation {
    private boolean[] seats = new boolean[10]; // 10 seats (index 0 to 9)

    // Method to reserve a seat
    public void reserveSeat(int seatNumber) throws SeatAlreadyBookedException {
        // 1. Handle invalid seat numbers
        if (seatNumber < 1 || seatNumber > 10) {
            throw new IllegalArgumentException("Seat number must be between 1 and 10.");
        }

        // 3. Throw custom exception if seat is already booked
        if (seats[seatNumber - 1]) {
            throw new SeatAlreadyBookedException("Seat " + seatNumber + " is already booked!");
        }

        seats[seatNumber - 1] = true;
        System.out.println("Success: Seat " + seatNumber + " has been reserved!");
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Reservation railway = new Reservation();

        System.out.println("===== RAILWAY RESERVATION SYSTEM =====");

        // Loop 4 times to demonstrate all cases (valid, booked, invalid range, non-numeric)
        for (int i = 1; i <= 4; i++) {
            try {
                System.out.print("Enter Seat Number to book (1 - 10): ");
                // 2. Throws InputMismatchException on non-integer input
                int seatNo = sc.nextInt();
                railway.reserveSeat(seatNo);
            } 
            // 4. Multiple catch clauses
            catch (SeatAlreadyBookedException e) {
                System.out.println("Booking Error: " + e.getMessage());
            } 
            catch (IllegalArgumentException e) {
                System.out.println("Invalid Seat Error: " + e.getMessage());
            } 
            catch (InputMismatchException e) {
                System.out.println("Input Error: Please enter a valid numeric seat number.");
                sc.next(); // Clear invalid token from scanner buffer
            } 
            // 5. Finally block for transaction completion status
            finally {
                System.out.println("Status: Reservation transaction completed.\n");
            }
        }

        sc.close();
    }
}
