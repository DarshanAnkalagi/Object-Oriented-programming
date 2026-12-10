// Abstract base class
abstract class EnergySource {
    int sourceId;
    String sourceName;
    double energyGenerated; // in kWh

    // Constructor
    EnergySource(int sourceId, String sourceName, double energyGenerated) {
        this.sourceId = sourceId;
        this.sourceName = sourceName;
        this.energyGenerated = energyGenerated;
    }

    // Abstract method
    abstract double calculateEfficiency();

    // Method to display source details and efficiency
    void display() {
        System.out.println("Source ID        : " + sourceId);
        System.out.println("Source Name      : " + sourceName);
        System.out.println("Energy Generated : " + energyGenerated + " kWh");
        System.out.printf("Efficiency       : %.2f%%\n", calculateEfficiency());
        System.out.println("-------------------------------");
    }
}

// Subclass 1: SolarEnergy
class SolarEnergy extends EnergySource {
    SolarEnergy(int sourceId, String sourceName, double energyGenerated) {
        super(sourceId, sourceName, energyGenerated);
    }

    @Override
    double calculateEfficiency() {
        return (energyGenerated / 5000.0) * 100;
    }
}

// Subclass 2: WindEnergy
class WindEnergy extends EnergySource {
    WindEnergy(int sourceId, String sourceName, double energyGenerated) {
        super(sourceId, sourceName, energyGenerated);
    }

    @Override
    double calculateEfficiency() {
        return (energyGenerated / 8000.0) * 100;
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        // Parent class reference for dynamic method dispatch
        EnergySource source;

        // Pointing reference to SolarEnergy object
        System.out.println("===== SOLAR ENERGY SOURCE =====");
        source = new SolarEnergy(201, "Rooftop Solar Plant", 3750);
        source.display();

        // Pointing reference to WindEnergy object
        System.out.println("===== WIND ENERGY SOURCE =====");
        source = new WindEnergy(202, "Coastal Wind Farm", 6400);
        source.display();
    }
}
