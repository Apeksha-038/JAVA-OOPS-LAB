
class BusReservation {
    boolean seatAvailable = true;

    // Without synchronization
    void bookSeat(String customer) {
        System.out.println(customer + " is checking the seat...");

        if (seatAvailable) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            seatAvailable = false;
            System.out.println(customer + " successfully booked the seat.");
        } else {
            System.out.println(customer + " could not book the seat.");
        }
    }

    // With synchronization
    synchronized void bookSeatSync(String customer) {
        System.out.println(customer + " is checking the seat...");

        if (seatAvailable) {
            seatAvailable = false;
            System.out.println(customer + " successfully booked the seat.");
        } else {
            System.out.println(customer + " could not book the seat.");
        }
    }
}

public class BusReservationDemo {
    public static void main(String[] args) {
        System.out.println("Submitted by: Apeksha Ashok Gaonkar");
        System.out.println("WITHOUT SYNCHRONIZATION");

        BusReservation bus1 = new BusReservation();

        Thread t1 = new Thread(() -> bus1.bookSeat("Customer 1"));
        Thread t2 = new Thread(() -> bus1.bookSeat("Customer 2"));

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("\nWITH SYNCHRONIZATION");

        BusReservation bus2 = new BusReservation();

        Thread t3 = new Thread(() -> bus2.bookSeatSync("Customer 1"));
        Thread t4 = new Thread(() -> bus2.bookSeatSync("Customer 2"));

        t3.start();
        t4.start();
        
    }
}
