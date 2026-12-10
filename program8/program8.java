import java.util.Scanner;

// Enumeration for Result Status
enum Result {
    PASS,
    FAIL,
    ABSENT
}

// Student class
class Student {
    String usn;
    String name;
    Integer marks;        // Wrapper class object to store marks
    Result resultStatus;  // Enum member

    // Constructor accepting primitive int and autoboxing to Integer wrapper
    Student(String usn, String name, int rawMarks) {
        this.usn = usn;
        this.name = name;
        this.marks = rawMarks; // Autoboxing: primitive int -> Integer object
        this.resultStatus = calculateResult();
    }

    // Method demonstrating unboxing during result evaluation
    Result calculateResult() {
        int m = this.marks; // Unboxing: Integer object -> primitive int

        if (m == -1) {
            return Result.ABSENT;
        } else if (m >= 40) {
            return Result.PASS;
        } else {
            return Result.FAIL;
        }
    }

    // Method to display student result details
    void displayResult() {
        System.out.println("USN           : " + usn);
        System.out.println("Name          : " + name);
        System.out.println("Marks (Object): " + marks); // Auto-unboxed / toString()
        System.out.println("Result Status : " + resultStatus);
        System.out.println("---------------------------------------");
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== ONLINE EXAMINATION RESULT SYSTEM =====");
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); // Consume newline

        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {
            System.out.print("\nEnter USN   : ");
            String usn = sc.nextLine();

            System.out.print("Enter Name  : ");
            String name = sc.nextLine();

            System.out.print("Enter Marks (-1 for Absent): ");
            int inputMarks = sc.nextInt();
            sc.nextLine(); // Consume newline

            // Autoboxing occurs inside Student constructor
            students[i] = new Student(usn, name, inputMarks);
        }

        System.out.println("\n===== EXAMINATION RESULT REPORT =====");
        for (Student s : students) {
            s.displayResult();
        }

        sc.close();
    }
}

