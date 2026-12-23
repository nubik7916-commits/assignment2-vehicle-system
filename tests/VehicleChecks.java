import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class VehicleChecks {
    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static void checkOutput(Vehicle vehicle, String expected) {
        PrintStream original = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(output));
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
        } finally {
            System.setOut(original);
        }
        String result = output.toString();
        check(result.contains(expected), "Missing output for " + expected);
        check(result.contains("started") && result.contains("stopped"), "Engine messages missing");
    }

    public static void main(String[] args) {
        Vehicle car = new Car("Toyota", 2021, 4, "Petrol");
        Vehicle bike = new Motorcycle("Honda", 2020, false);
        Vehicle truck = new Truck("Volvo", 2019, 12.5, 3);
        checkOutput(car, "Car | Doors: 4");
        checkOutput(bike, "Motorcycle | Sidecar: No");
        checkOutput(truck, "Truck | Capacity: 12.5");
        Driver first = new Driver("Ayan Sapar", "DL-1042");
        Driver second = new Driver("Dana Omar", "DL-2086");
        car.assignDriver(first);
        bike.assignDriver(first);
        check(first.getVehicles().size() == 2, "A driver can have two vehicles");
        car.assignDriver(second);
        check(car.getDriver() == second && first.getVehicles().size() == 1
                && second.getVehicles().size() == 1, "Reassignment updates both sides");
        Vehicle[] fleet = {car, bike, truck};
        check(fleet[0] instanceof Car && fleet[1] instanceof Motorcycle
                && fleet[2] instanceof Truck, "Mixed vehicle array");
        try {
            truck.assignDriver(null);
            throw new AssertionError("Null driver should be rejected");
        } catch (IllegalArgumentException expected) {
            check(truck.getDriver() == null, "Rejected assignment leaves vehicle unchanged");
        }
        System.out.println("All vehicle checks passed.");
    }
}
