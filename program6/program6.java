import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Accept student's email address
        System.out.print("Enter student's email address: ");
        String rawEmail = sc.nextLine();

        // 9. Remove leading or trailing spaces using trim()
        String email = rawEmail.trim();
        System.out.println("9. Trimmed Email         : " + email);

        // 1. Determine and display the length of the email address
        System.out.println("1. Length of Email       : " + email.length());

        // Find position of '@' symbol
        int atIndex = email.indexOf('@');

        if (atIndex != -1) {
            // 2. Extract and display the username (before '@')
            String username = email.substring(0, atIndex);
            System.out.println("2. Username              : " + username);

            // 3. Extract and display the domain name (after '@') and compare with "bmsce.ac.in"
            String domain = email.substring(atIndex + 1);
            System.out.println("3. Domain Name           : " + domain);
            if (domain.equalsIgnoreCase("bmsce.ac.in")) {
                System.out.println("   Valid BMSCE Domain?   : Yes (Belongs to bmsce.ac.in)");
            } else {
                System.out.println("   Valid BMSCE Domain?   : No");
            }
        } else {
            System.out.println("Invalid email format: '@' symbol missing.");
        }

        // 4. Convert the complete email address to lowercase
        String lowerEmail = email.toLowerCase();
        System.out.println("4. Lowercase Email       : " + lowerEmail);

        // 5. Check whether the email starts with a given prefix
        System.out.print("Enter prefix to check (e.g., 1BM25): ");
        String prefix = sc.nextLine();
        if (email.startsWith(prefix)) {
            System.out.println("5. Starts with '" + prefix + "'?  : Yes");
        } else {
            System.out.println("5. Starts with '" + prefix + "'?  : No");
        }

        // 6. Check whether the email ends with the valid domain "bmsce.ac.in"
        boolean endsWithDomain = lowerEmail.endsWith("bmsce.ac.in");
        System.out.println("6. Ends with 'bmsce.ac.in'?: " + (endsWithDomain ? "Yes" : "No"));

        // 7. Replace the domain "bmsce.ac.in" with "cse.bmsce.ac.in"
        String updatedEmail = lowerEmail.replace("bmsce.ac.in", "cse.bmsce.ac.in");
        System.out.println("7. Updated Domain Email  : " + updatedEmail);

        // 8. Check whether the email contains a specific character or sequence
        System.out.print("Enter sequence to search (e.g., cse): ");
        String seq = sc.nextLine();
        boolean hasSequence = lowerEmail.contains(seq.toLowerCase());
        System.out.println("8. Contains '" + seq + "'?       : " + (hasSequence ? "Yes" : "No"));

        // 10. Compare two email addresses ignoring case differences
        System.out.print("Enter second email to compare: ");
        String secondEmail = sc.nextLine().trim();
        boolean isIdentical = email.equalsIgnoreCase(secondEmail);
        System.out.println("10. Emails Identical (Ignore Case)?: " + (isIdentical ? "Yes" : "No"));

        sc.close();
    }
}
