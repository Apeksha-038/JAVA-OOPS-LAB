
import java.util.Scanner;

abstract class EnergySource {
    int sourceID;
    String sourceName;
    double energyGenerated;

    EnergySource(int id, String name, double energy) {
        sourceID = id;
        sourceName = name;
        energyGenerated = energy;
    }

    abstract double calculateEfficiency();

    void display() {
        System.out.println("Source ID: " + sourceID);
        System.out.println("Source Name: " + sourceName);
        System.out.println("Energy Generated: " + energyGenerated + " kWh");
        System.out.println("Efficiency: " +
                calculateEfficiency() + "%");
    }
}

class SolarEnergy extends EnergySource {
    SolarEnergy(int id, String name, double energy) {
        super(id, name, energy);
    }

    double calculateEfficiency() {
        return (energyGenerated / 5000) * 100;
    }
}

class WindEnergy extends EnergySource {
    WindEnergy(int id, String name, double energy) {
        super(id, name, energy);
    }

    double calculateEfficiency() {
        return (energyGenerated / 8000) * 100;
    }
}

public class EnergyDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Solar Source ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Solar Source Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Energy Generated: ");
        double energy = sc.nextDouble();

        EnergySource e = new SolarEnergy(id, name, energy);
        System.out.println("\nSolar Energy Details:");
        e.display();

        sc.nextLine();
        System.out.print("\nEnter Wind Source ID: ");
        id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Wind Source Name: ");
        name = sc.nextLine();

        System.out.print("Enter Energy Generated: ");
        energy = sc.nextDouble();

        e = new WindEnergy(id, name, energy);
        System.out.println("\nWind Energy Details:");
        e.display();

        sc.close();
        System.out.println("Submitted by: Apeksha Ashok Gaonkar - 1WA25CS038");
    }
}
