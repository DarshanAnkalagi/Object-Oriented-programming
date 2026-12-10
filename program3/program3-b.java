// Interface
interface ParkingCharge {
    double calculateCharge();
    void displayParkingDetails();
}

// Base class
class VehicleParking {
    String vehicleNumber;
    String vehicleType;
    int parkingHours;

    // Constructor
    VehicleParking(String vehicleNumber, String vehicleType, int parkingHours) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.parkingHours = parkingHours;
    }
}

// Subclass 1: TwoWheeler
class TwoWheeler extends VehicleParking implements ParkingCharge {
    TwoWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Two-Wheeler", parkingHours);
    }

    @Override
    public double calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 20;
        } else {
            return (2 * 20) + ((parkingHours - 2) * 10);
        }
    }

    @Override
    public void displayParkingDetails() {
        System.out.println("Vehicle Number       : " + vehicleNumber);
        System.out.println("Vehicle Type         : " + vehicleType);
        System.out.println("Parking Hours        : " + parkingHours + " hrs");
        System.out.println("Total Parking Charge : Rs. " + calculateCharge());
        System.out.println("------------------------------------");
    }
}

// Subclass 2: FourWheeler
class FourWheeler extends VehicleParking implements ParkingCharge {
    FourWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Four-Wheeler", parkingHours);
    }

    @Override
    public double calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 50;
        } else {
            return (2 * 50) + ((parkingHours - 2) * 30);
        }
    }

    @Override
    public void displayParkingDetails() {
        System.out.println("Vehicle Number       : " + vehicleNumber);
        System.out.println("Vehicle Type         : " + vehicleType);
        System.out.println("Parking Hours        : " + parkingHours + " hrs");
        System.out.println("Total Parking Charge : Rs. " + calculateCharge());
        System.out.println("------------------------------------");
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        // Interface reference for runtime polymorphism
        ParkingCharge parking;

        // Pointing reference to TwoWheeler object
        System.out.println("===== TWO WHEELER PARKING =====");
        parking = new TwoWheeler("KA-01-AB-1234", 5);
        parking.displayParkingDetails();

        // Pointing reference to FourWheeler object
        System.out.println("===== FOUR WHEELER PARKING =====");
        parking = new FourWheeler("KA-05-XY-9876", 4);
        parking.displayParkingDetails();
    }
}
