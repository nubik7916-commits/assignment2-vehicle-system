public class Main {
    public static void main(String[] args) {
        Driver firstDriver = new Driver("Ayan Sapar", "DL-1042");
        Driver secondDriver = new Driver("Dana Omar", "DL-2086");

        Vehicle car = new Car("Toyota", 2021, 4, "Petrol");
        Vehicle motorcycle = new Motorcycle("Honda", 2020, false);
        Vehicle truck = new Truck("Volvo", 2019, 12.5, 3);
        car.assignDriver(firstDriver);
        motorcycle.assignDriver(firstDriver);
        truck.assignDriver(secondDriver);

        Vehicle[] fleet = {car, motorcycle, truck};
        for (Vehicle vehicle : fleet) {
            if (vehicle == null) {
                continue;
            }
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
            if (vehicle.getDriver() != null) {
                System.out.print("Driver: ");
                vehicle.getDriver().displayDriverInfo();
            } else {
                System.out.println("Driver: unassigned");
            }
            System.out.println();
        }
    }
}
