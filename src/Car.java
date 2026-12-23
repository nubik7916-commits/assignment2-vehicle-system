public class Car extends Vehicle {
    private final int doors;
    private final String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        if (doors <= 0 || fuelType == null || fuelType.isBlank()) {
            throw new IllegalArgumentException("Doors and fuel type are required.");
        }
        this.doors = doors;
        this.fuelType = fuelType;
    }

    @Override
    public void startEngine() {
        System.out.println("Car engine started.");
    }

    @Override
    public void stopEngine() {
        System.out.println("Car engine stopped.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println(" | Car | Doors: " + doors + " | Fuel: " + fuelType);
    }
}
