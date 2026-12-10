class BusReservation {
    // Array to maintain availability of 10 seats (true = available, false = booked)
    private boolean[] seats = new boolean[10];

    public BusReservation() {
        for (int i = 0; i < seats.length; i++) {
            seats[i] = true; // Initially all seats are available
        }
    }

    // 1. Unsynchronized method (Causes Race Condition)
    public void bookSeatUnsync(String customerName, int seatNumber) {
        int index = seatNumber - 1;
        System.out.println(customerName + " checking Seat " + seatNumber + "... (Available: " + seats[index] + ")");

        if (seats[index]) {
            try {
                // Simulate processing delay so another thread enters before booking completes
                Thread.sleep(200);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
            seats[index] = false;
            System.out.println(customerName + " successfully booked Seat " + seatNumber + "!  <-- DOUBLE BOOKING!");
        } else {
            System.out.println("Sorry " + customerName + ", Seat " + seatNumber + " is already booked!");
        }
    }

    // 2. Synchronized method (Thread-Safe: only one thread accesses at a time)
    public synchronized void bookSeatSync(String customerName, int seatNumber) {
        int index = seatNumber - 1;
        System.out.println(customerName + " checking Seat " + seatNumber + "... (Available: " + seats[index] + ")");

        if (seats[index]) {
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
            seats[index] = false;
            System.out.println(customerName + " successfully booked Seat " + seatNumber + "!");
        } else {
            System.out.println("Sorry " + customerName + ", Seat " + seatNumber + " is already booked!");
        }
    }
}

// Customer Thread class
class Customer extends Thread {
    BusReservation bus;
    String customerName;
    int seatNumber;
    boolean useSync;

    Customer(BusReservation bus, String customerName, int seatNumber, boolean useSync) {
        this.bus = bus;
        this.customerName = customerName;
        this.seatNumber = seatNumber;
        this.useSync = useSync;
    }

    @Override
    public void run() {
        if (useSync) {
            bus.bookSeatSync(customerName, seatNumber);
        } else {
            bus.bookSeatUnsync(customerName, seatNumber);
        }
    }
}

// Main class
public class Main {
    public static void main(String[] args) throws InterruptedException {
        // Part 1: Without Synchronization (Race Condition)
        System.out.println("=== 1. WITHOUT SYNCHRONIZATION (Race Condition) ===");
        BusReservation bus1 = new BusReservation();
        Customer c1 = new Customer(bus1, "Customer-1", 5, false);
        Customer c2 = new Customer(bus1, "Customer-2", 5, false);

        c1.start();
        c2.start();
        c1.join();
        c2.join();

        // Part 2: With Synchronization (Thread-Safe)
        System.out.println("\n=== 2. WITH SYNCHRONIZATION (Thread-Safe) ===");
        BusReservation bus2 = new BusReservation();
        Customer cA = new Customer(bus2, "Customer-A", 5, true);
        Customer cB = new Customer(bus2, "Customer-B", 5, true);

        cA.start();
        cB.start();
        cA.join();
        cB.join();
    }
}
