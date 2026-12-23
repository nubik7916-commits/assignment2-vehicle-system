public abstract class Vehicle {
    private final String brand;
    private final int year;
    private Driver driver;

    protected Vehicle(String brand, int year) {
        if (brand == null || brand.isBlank() || year <= 0) {
            throw new IllegalArgumentException("A brand and a positive year are required.");
        }
        this.brand = brand;
        this.year = year;
    }

    public abstract void startEngine();
    public abstract void stopEngine();

    public void displayInfo() {
        System.out.print(brand + " (" + year + ")");
    }

    // Keep both ends of the association in sync when a driver changes.
    public void assignDriver(Driver newDriver) {
        if (newDriver == null) {
            throw new IllegalArgumentException("Driver cannot be null.");
        }
        if (driver == newDriver) {
            return;
        }
        if (driver != null) {
            driver.removeVehicle(this);
        }
        driver = newDriver;
        driver.addVehicle(this);
    }

    public Driver getDriver() {
        return driver;
    }
}
