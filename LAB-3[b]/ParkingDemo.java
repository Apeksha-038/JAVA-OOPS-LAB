
import java.util.Scanner;

interface ParkingCharge {
    double calculateCharge();
    void displayParkingDetails();
}

class VehicleParking {
    String vehicleNumber, vehicleType;
    int parkingHours;

    VehicleParking(String number, String type, int hours) {
        vehicleNumber = number;
        vehicleType = type;
        parkingHours = hours;
    }
}

class TwoWheeler extends VehicleParking
        implements ParkingCharge {
    TwoWheeler(String n, int h) {
        super(n, "Two Wheeler", h);
    }

    public double calculateCharge() {
        if (parkingHours <= 2)
            return parkingHours * 20;
        return 40 + (parkingHours - 2) * 10;
    }

    public void displayParkingDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + parkingHours);
        System.out.println("Charge: Rs." + calculateCharge());
    }
}

class FourWheeler extends VehicleParking
        implements ParkingCharge {
    FourWheeler(String n, int h) {
        super(n, "Four Wheeler", h);
    }

    public double calculateCharge() {
        if (parkingHours <= 2)
            return parkingHours * 50;
        return 100 + (parkingHours - 2) * 30;
    }

    public void displayParkingDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + parkingHours);
        System.out.println("Charge: Rs." + calculateCharge());
    }
}

public class ParkingDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter vehicle number: ");
        String number = sc.nextLine();

        System.out.print("Enter vehicle type (2 or 4): ");
        int type = sc.nextInt();

        System.out.print("Enter parking hours: ");
        int hours = sc.nextInt();

        ParkingCharge p;

        if (type == 2)
            p = new TwoWheeler(number, hours);
        else if (type == 4)
            p = new FourWheeler(number, hours);
        else {
            System.out.println("Invalid vehicle type.");
            sc.close();
            return;
        }

        System.out.println("\nParking Details:");
        p.displayParkingDetails();
        System.out.println("Submitted by: Apeksha Ashok Gaonkar - 1WA25CS038");
        sc.close();
        
    }
}
