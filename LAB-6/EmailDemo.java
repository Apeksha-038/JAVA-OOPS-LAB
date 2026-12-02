
import java.util.Scanner;

public class EmailDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter email address: ");
        String email = sc.nextLine();

        System.out.println("Length: " + email.length());

        int pos = email.indexOf('@');

        if (pos == -1 || pos == 0 || pos == email.length() - 1) {
            System.out.println("Invalid email format.");
            sc.close();
            return;
        }

        String username = email.substring(0, pos);
        String domain = email.substring(pos + 1);

        System.out.println("Username: " + username);
        System.out.println("Domain: " + domain);

        if (domain.equalsIgnoreCase("bmsce.ac.in"))
            System.out.println("Belongs to BMSCE.");
        else
            System.out.println("Does not belong to BMSCE.");

        String lower = email.toLowerCase();
        System.out.println("Lowercase email: " + lower);

        System.out.print("Enter prefix to check: ");
        String prefix = sc.nextLine();

        if (email.startsWith(prefix))
            System.out.println("Email starts with the prefix.");
        else
            System.out.println("Email does not start with the prefix.");

        if (lower.endsWith("@bmsce.ac.in"))
            System.out.println("Email ends with valid domain.");
        else
            System.out.println("Email does not end with valid domain.");

        System.out.println("Updated email: " +
                lower.replace("@bmsce.ac.in",
                              "@cse.bmsce.ac.in"));

        System.out.print("Enter sequence to search: ");
        String sequence = sc.nextLine();

        if (lower.contains(sequence.toLowerCase()))
            System.out.println("Sequence found.");
        else
            System.out.println("Sequence not found.");

        System.out.print("Enter email with spaces if needed: ");
        String spacedEmail = sc.nextLine();
        System.out.println("Trimmed email: " + spacedEmail.trim());

        System.out.print("Enter another email to compare: ");
        String email2 = sc.nextLine();

        if (email.trim().equalsIgnoreCase(email2.trim()))
            System.out.println("Emails are identical.");
        else
            System.out.println("Emails are different.");
        System.out.println("Submitted by: Apeksha Ashok Gaonkar - 1WA25CS038");
        sc.close();
    }
}
