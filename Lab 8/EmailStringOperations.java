import java.util.Scanner;

public class EmailStringOperations {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student email address: ");
        String email = sc.nextLine();

        System.out.println("Length of email: " + email.length());

        int atIndex = email.indexOf('@');

        if (atIndex != -1) {
            String username = email.substring(0, atIndex);
            System.out.println("Username: " + username);

            String domain = email.substring(atIndex + 1);
            System.out.println("Domain: " + domain);

            if (domain.equalsIgnoreCase("bmsce.ac.in")) {
                System.out.println("Belongs to BMSCE institution.");
            } else {
                System.out.println("Does not belong to BMSCE institution.");
            }
        } else {
            System.out.println("Invalid email format: @ symbol missing.");
        }

        String lowerEmail = email.toLowerCase();
        System.out.println("Lowercase email: " + lowerEmail);

        System.out.print("Enter student registration prefix: ");
        String prefix = sc.nextLine();

        if (email.startsWith(prefix)) {
            System.out.println("Email starts with the given prefix.");
        } else {
            System.out.println("Email does not start with the given prefix.");
        }

        if (email.toLowerCase().endsWith("bmsce.ac.in")) {
            System.out.println("Email ends with valid domain.");
        } else {
            System.out.println("Email does not end with valid domain.");
        }

        String updatedEmail = email.replace(
            "bmsce.ac.in", "cse.bmsce.ac.in"
        );
        System.out.println("Updated email: " + updatedEmail);

        System.out.print("Enter character or sequence to search: ");
        String search = sc.nextLine();

        if (email.contains(search)) {
            System.out.println("Email contains: " + search);
        } else {
            System.out.println("Email does not contain: " + search);
        }

        String trimmedEmail = email.trim();
        System.out.println("Trimmed email: " + trimmedEmail);

        System.out.print("Enter another email address: ");
        String email2 = sc.nextLine();

        if (trimmedEmail.equalsIgnoreCase(email2.trim())) {
            System.out.println("Both email addresses are identical.");
        } else {
            System.out.println("Both email addresses are different.");
        }

        sc.close();
    }
}
