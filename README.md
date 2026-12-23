# Vehicle Management System

I made this Java project for Assignment 2. I used an abstract class and three subclasses to model a car, a motorcycle and a truck. I also added drivers and a small fleet array.

## A. Project overview

I put the brand, year and assigned driver in `Vehicle`. I made the class abstract because I wanted each vehicle type to provide its own engine messages. I used `Driver` to store the driver's name and license number. I assigned the same driver to the car and motorcycle to show that a driver can be linked to more than one vehicle.

## B. Class hierarchy

- In `Vehicle`, I declared `startEngine()` and `stopEngine()` as abstract and wrote the common part of `displayInfo()`.
- In `Car`, I added the door count and fuel type.
- In `Motorcycle`, I added the sidecar flag.
- In `Truck`, I added capacity in tonnes and the axle count.
- In `Driver`, I kept a list of assigned vehicles. I update the list when I change a vehicle's driver.
- In `Main`, I created the objects and looped through a `Vehicle[]`.

I called `super(brand, year)` in each subclass constructor. I overrode the engine methods and `displayInfo()` in each subclass. I called `super.displayInfo()` before printing the details for each type.

I kept the fields private. I made the base constructor protected so I could call it from the subclasses. I used default package access for the methods that update the driver's vehicle list.

![Class diagram](docs/uml-diagram.svg)

## C. Compile and run

I compiled the source files and ran `Main` with these commands in PowerShell.

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out src/*.java
java -cp out Main
```

I also compiled and ran the checks.

```powershell
javac -cp out -d out tests/VehicleChecks.java
java -cp out VehicleChecks
```

I got `All vehicle checks passed.` The checks cover the three vehicle types, a mixed array, shared drivers, reassignment and a null driver.

## D. Program output

![Output from Main](docs/screenshots/program-output.svg)

I used the console output from `Main` for this image. I saw two vehicles listed for Ayan and one for Dana.

## E. Reflection

I saved some repetition by moving the brand and year into `Vehicle`. In `Main`, I could call the same methods in the loop for every vehicle. The overridden methods printed the details for the actual vehicle type.

I had to decide which members the subclasses needed to access. I used a protected constructor for chaining and kept the fields private. I used default access for the driver list updates because those methods are shared within the package. I returned a read-only list so callers could not change it directly.

## Project layout

```text
src/          Java source files
tests/        Standalone checks
docs/         Class diagram and program output
README.md     Project report
```
