# Vehicle Management System

Assignment 2 for Object-Oriented Programming. This Java program keeps a small fleet of vehicles and their drivers. It uses a `Vehicle[]` to run the same sequence of calls on a car, a motorcycle and a truck.

## A. Project overview

`Vehicle` contains the common brand, year and driver reference. It is abstract because each kind of vehicle supplies its own engine messages. The subclasses reuse the base constructor and the common part of the display. A vehicle holds its assigned `Driver`, while a driver keeps a list of associated vehicles. In the example, one driver has two vehicles.

## B. Class hierarchy

| Class | Role |
| --- | --- |
| `Vehicle` | Abstract superclass with `startEngine()`, `stopEngine()`, `displayInfo()` and driver assignment. |
| `Car` | Adds the door count and fuel type. |
| `Motorcycle` | Adds the sidecar flag. |
| `Truck` | Adds capacity in tonnes and the axle count. |
| `Driver` | Stores a name, license number and the vehicles assigned to that driver. |
| `Main` | Creates the objects, assigns drivers and loops through the fleet. |

Each subclass calls `super(brand, year)` and overrides the engine methods and `displayInfo()`. The display override calls `super.displayInfo()` to print the common details first. The fields are private. The base constructor is protected so subclasses can call it. The driver update methods use default package access so the classes in the same package can keep both sides of the relationship in sync.

Each vehicle stores one driver reference. A driver can be shared by several vehicles, and reassignment removes the vehicle from the previous driver's list. The list returned by `getVehicles()` cannot be modified by callers.

![Class diagram](docs/uml-diagram.svg)

## C. Compile and run

Install a JDK and open a terminal in the repository folder. Run these commands in PowerShell.

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out src/*.java
java -cp out Main
```

Run the standalone checks after compiling the source.

```powershell
javac -cp out -d out tests/VehicleChecks.java
java -cp out VehicleChecks
```

The checks cover each subclass's output, a mixed vehicle array, shared drivers, reassignment and a null driver. The expected final line is `All vehicle checks passed.`

## D. Program output

![Output from Main](docs/screenshots/program-output.svg)

The image is a formatted capture of the actual console output from `java -cp out Main`. The car and motorcycle share a driver, so both show two vehicles. The truck's driver has one.

## E. Reflection

Putting the brand and year in `Vehicle` saved repeating the same fields and constructor checks in every subclass. The loop in `Main` only needs a `Vehicle` reference. Java calls the method for the actual type, so each vehicle can show its own details and engine messages.

The tricky part was deciding which members should be visible. The constructor is protected for constructor chaining, while the fields stay private. The driver update methods have package access because the vehicle and driver need to update the association together. Keeping the list read-only for callers helps prevent the two sides from getting out of sync.

## Project layout

```text
src/          Java source files
tests/        Standalone checks
docs/         Class diagram and program output
README.md     Report and run instructions
```
