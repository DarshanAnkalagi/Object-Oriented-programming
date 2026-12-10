import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

class Student {
    String usn;
    String name;
    String branch;
    double cgpa;

    Student(String usn, String name, String branch, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    @Override
    public String toString() {
        return "USN: " + usn + " | Name: " + name + " | Branch: " + branch + " | CGPA: " + cgpa;
    }
}

public class PlacementSystem {
    private ArrayList<Student> studentList = new ArrayList<>();
    private HashMap<String, Student> studentMap = new HashMap<>();

    // Register student in both ArrayList and HashMap
    public void registerStudent(Student s) {
        if (studentMap.containsKey(s.usn)) {
            System.out.println("Student with USN " + s.usn + " is already registered.");
            return;
        }
        studentList.add(s);
        studentMap.put(s.usn, s);
        System.out.println("Registered: " + s.usn + " - " + s.name);
    }

    // Search student by USN using HashMap
    public void searchByUSN(String usn) {
        System.out.println("\n--- Search by USN: " + usn + " ---");
        Student s = studentMap.get(usn);
        if (s != null) {
            System.out.println("Found -> " + s);
        } else {
            System.out.println("Student with USN " + usn + " not found.");
        }
    }

    // Remove student record from both collections
    public void removeRecord(String usn) {
        System.out.println("\n--- Remove Record: " + usn + " ---");
        Student removed = studentMap.remove(usn);
        if (removed != null) {
            studentList.remove(removed);
            System.out.println("Removed student with USN " + usn + ".");
        } else {
            System.out.println("Student with USN " + usn + " not found.");
        }
    }

    // Display all registered students using Iterator
    public void displayAll() {
        System.out.println("\n--- All Registered Students (via Iterator) ---");
        Iterator<Student> it = studentList.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }

    public static void main(String[] args) {
        PlacementSystem system = new PlacementSystem();
        System.out.println("===== COLLEGE PLACEMENT REGISTRATION SYSTEM =====");

        system.registerStudent(new Student("1BM25CS012", "Karthik Bhat", "CSE", 8.85));
        system.registerStudent(new Student("1BM25IS034", "Sneha Hegde", "ISE", 9.15));
        system.registerStudent(new Student("1BM25EC008", "Rahul Kulkarni", "ECE", 8.40));

        system.searchByUSN("1BM25IS034");
        system.removeRecord("1BM25EC008");
        system.displayAll();
    }
}
