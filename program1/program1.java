import java.util.Scanner;
 
class Student {
    String usn, name;
    static Scanner sc = new Scanner(System.in);
 
    void acceptDetails() {
        System.out.print("Enter USN: ");
        usn = sc.nextLine();
 
        System.out.print("Enter Name: ");
        name = sc.nextLine();
    }
 
    void displayDetails() {
        System.out.println("USN: " + usn);
        System.out.println("Name: " + name);
    }
}
 
public class Studenttest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();
 
        Student[] s = new Student[n];
 
        for (int i = 0; i < n; i++) {
            s[i] = new Student();
 
            System.out.println("\nEnter details of Student " + (i + 1));
            s[i].acceptDetails();
        }
 
        System.out.println("\nStudent Details:");
 
        for (int i = 0; i < n; i++) {
            s[i].displayDetails();
        }
 
        sc.close();
    }
}

