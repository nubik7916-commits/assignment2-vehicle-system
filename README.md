# Vehicle Management System

## A. Project overview

This Java program creates a car, a motorcycle and a truck. Each vehicle has a driver. The car and motorcycle share the same driver.

## B. Class hierarchy

- `Vehicle` is an abstract class. It stores the brand, year and driver.
- `Car` adds the number of doors and fuel type.
- `Motorcycle` adds a sidecar flag.
- `Truck` adds capacity and the number of axles.
- `Driver` stores a name, license number and a list of vehicles.
- `Main` creates the objects and runs the fleet loop.

The subclasses use `super` to set the brand and year. They override the engine methods and `displayInfo()` to show their own details. The fields are private. The base constructor is protected, and the driver list methods have package access.

A vehicle holds one driver reference. A driver can be linked to several vehicles. This shared link shows aggregation.

![Class diagram](docs/uml-diagram.svg)

## C. Compile and run

I used these PowerShell commands to compile and run the program.

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out src/*.java
java -cp out Main
```

The checks passed with the following commands.

```powershell
javac -cp out -d out tests/VehicleChecks.java
java -cp out VehicleChecks
```

## D. Program output

![Output from Main](docs/screenshots/program-output.svg)

The output shows two vehicles for Ayan and one for Dana. The image contains the formatted console output.

## E. Reflection

Using `Vehicle` helped me avoid repeating the brand and year in every class. The loop could call the same methods for all three vehicles. Each type then printed its own message.

Choosing access levels took some thought. The protected constructor works with `super`, and the private fields stay inside their classes. The driver list is read-only for callers, so it cannot be changed by accident.
