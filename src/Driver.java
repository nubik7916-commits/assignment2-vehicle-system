import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Driver {
    private final String name;
    private final String licenseNumber;
    private final List<Vehicle> vehicles = new ArrayList<>();

    public Driver(String name, String licenseNumber) {
        if (name == null || name.isBlank() || licenseNumber == null || licenseNumber.isBlank()) {
            throw new IllegalArgumentException("Name and license number are required.");
        }
        this.name = name;
        this.licenseNumber = licenseNumber;
    }

    // Package access keeps relationship updates inside the vehicle classes' package.
    void addVehicle(Vehicle vehicle) {
        if (vehicle != null && !vehicles.contains(vehicle)) {
            vehicles.add(vehicle);
        }
    }

    void removeVehicle(Vehicle vehicle) {
        vehicles.remove(vehicle);
    }

    public List<Vehicle> getVehicles() {
        return Collections.unmodifiableList(vehicles);
    }

    public void displayDriverInfo() {
        System.out.println(name + " | License: " + licenseNumber + " | Vehicles: " + vehicles.size());
    }
}
