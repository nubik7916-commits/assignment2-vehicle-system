# Vehicle Management System

## A. Project overview

The program creates a small fleet with a car, a motorcycle and a truck. Each vehicle has a driver assigned to it. The car and motorcycle share a driver, which also shows how one driver can be associated with more than one vehicle.

I used an abstract `Vehicle` class for the information all three types share. The subclasses provide their own engine messages and display their extra details. The fleet is stored in a `Vehicle[]`, so the same loop in `Main` can process all three types.

## B. Class hierarchy

- `Vehicle` holds the brand, year and driver reference. It declares `startEngine()` and `stopEngine()` as abstract methods and supplies the common part of `displayInfo()`.
- `Car` adds the number of doors and the fuel type.
- `Motorcycle` adds a flag for the sidecar.
- `Truck` adds capacity in tonnes and the number of axles.
- `Driver` holds the name, license number and a list of associated vehicles.
- `Main` creates the objects, assigns the drivers and prints the results.

The subclass constructors call `super(brand, year)`. Each subclass overrides the engine methods and `displayInfo()`. In the display method, `super.displayInfo()` prints the shared details before the subclass adds its own.

The fields are private. The base constructor is protected so subclasses can call it. The driver list update methods have default package access, which lets the classes in the same package keep the two sides of the association in sync. When a vehicle changes drivers, it is removed from the old driver's list.

![Class diagram](docs/uml-diagram.svg)

## C. Compile and run

I compiled the source and ran the program in PowerShell with the following commands.

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out src/*.java
java -cp out Main
```

The standalone checks were run after compilation.

```powershell
javac -cp out -d out tests/VehicleChecks.java
java -cp out VehicleChecks
```

The checks passed and printed `All vehicle checks passed.` They cover the three vehicle types, shared drivers, reassignment and a null driver.

## D. Program output

![Output from Main](docs/screenshots/program-output.svg)

The image shows the console output formatted for the report. Ayan appears twice with two vehicles because he is assigned to the car and motorcycle. Dana is assigned to the truck only.

## E. Reflection

Keeping the brand and year in `Vehicle` saved some repetition in the constructors. The useful part of the array was that the loop in `Main` could call the same methods for every item. Java selected the override for the actual vehicle, which made the different messages appear without a separate type check for each one.

The access modifiers took a little more thought. A protected constructor was enough for constructor chaining, while the fields could stay private. The driver list updates needed package access so the association could be maintained from `Vehicle`. I returned a read-only list to prevent callers from changing it without updating the vehicle.

## Project layout

```text
src/          Java source files
tests/        Standalone checks
docs/         Class diagram and program output
README.md     Project report
```
