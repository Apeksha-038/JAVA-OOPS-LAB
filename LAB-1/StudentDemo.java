import java.util.Scanner;

class Student {
    String USN, name;

    void accept(Scanner sc) {
        System.out.print("Enter USN: ");
        USN = sc.nextLine();

        System.out.print("Enter Name: ");
        name = sc.nextLine();
    }

    void display() {
        System.out.println("USN: " + USN);
        System.out.println("Name: " + name);
    }
}

public class StudentDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = Integer.parseInt(sc.nextLine());

        Student[] s = new Student[n];

        for (int i = 0; i < n; i++) {
            s[i] = new Student();
            System.out.println("\nStudent " + (i + 1));
            s[i].accept(sc);
        }

        System.out.println("\nStudent Details");
        for (int i = 0; i < n; i++) {
            s[i].display();
        }

        sc.close();
        System.out.println("Submitted by: Apeksha Ashok Gaonkar - 1WA25CS038");
        }
    }
