
import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Reservation {
    boolean[] seats = new boolean[6];

    void reserveSeat(int seat)
            throws SeatAlreadyBookedException {
        if (seat < 1 || seat > 5)
            throw new IllegalArgumentException(
                    "Invalid seat number. Choose 1 to 5.");

        if (seats[seat])
            throw new SeatAlreadyBookedException(
                    "Seat already booked.");

        seats[seat] = true;
        System.out.println("Seat " + seat + " booked successfully.");
    }
}

public class RailwayDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();

        try {
            System.out.print("Enter seat number (1-5): ");
            int seat = sc.nextInt();
            r.reserveSeat(seat);
        } catch (SeatAlreadyBookedException e) {
            System.out.println(e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (java.util.InputMismatchException e) {
            System.out.println("Incorrect input. Enter an integer.");
        } finally {
            System.out.println("Transaction completed.");
            System.out.println("Submitted by: Apeksha Ashok Gaonkar - 1WA25CS038");
            sc.close();
        }
    }
}
