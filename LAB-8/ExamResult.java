
import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class Student {
    String USN, Name;
    Integer Marks;
    Result status;

    void accept(Scanner sc) {
        System.out.print("Enter USN: ");
        USN = sc.nextLine();

        System.out.print("Enter Name: ");
        Name = sc.nextLine();

        System.out.print("Enter Marks: ");
        Marks = sc.nextInt();  

        int m = Marks;         

        if (m == -1) {
            status = Result.ABSENT;
        } else if (m >= 40) {
            status = Result.PASS;
        } else {
            status = Result.FAIL;
        }
    }

    void display() {
        System.out.println("\n--- Student Result ---");
        System.out.println("USN: " + USN);
        System.out.println("Name: " + Name);
        System.out.println("Marks: " + Marks);
        System.out.println("Result: " + status);
    }
}

public class ExamResult {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student s = new Student();

        s.accept(sc);
        s.display();

        sc.close();
        System.out.println("Submitted by: Apeksha Ashok Gaonkar");
    }
}
