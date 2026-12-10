import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

// Generic class with two type parameters
class PatientRecord<T1, T2> {
    private T1 patientID;
    private T2 doctorAssigned;

    // Method to store patient details
    public void addRecord(T1 patientID, T2 doctorAssigned) {
        this.patientID = patientID;
        this.doctorAssigned = doctorAssigned;
    }

    // Method to display stored records
    public void displayRecord() {
        System.out.println("Patient ID      : " + patientID);
        System.out.println("Doctor Assigned : " + doctorAssigned);
        System.out.println("------------------------------------");
    }
}

// Main class
public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("===== HOSPITAL PATIENT RECORD SYSTEM =====");

        // 1. Object for Alphanumeric Patient ID and Doctor Name
        PatientRecord<String, String> record1 = new PatientRecord<>();
        System.out.println("--- Record 1 (Alphanumeric Patient ID) ---");
        System.out.print("Enter Alphanumeric Patient ID : ");
        String alphaId = br.readLine();
        System.out.print("Enter Doctor Assigned         : ");
        String doctor1 = br.readLine();
        record1.addRecord(alphaId, doctor1);

        // 2. Object for Numeric Patient ID (entered as String) and Doctor Name
        PatientRecord<String, String> record2 = new PatientRecord<>();
        System.out.println("\n--- Record 2 (Numeric Patient ID as String) ---");
        System.out.print("Enter Numeric Patient ID      : ");
        String numericId = br.readLine();
        System.out.print("Enter Doctor Assigned         : ");
        String doctor2 = br.readLine();
        record2.addRecord(numericId, doctor2);

        // Display all patient records
        System.out.println("\n===== STORED PATIENT RECORDS =====");
        record1.displayRecord();
        record2.displayRecord();
    }
}
