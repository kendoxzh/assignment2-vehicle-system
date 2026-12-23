# Vehicle Management System

Assignment 2 — Object-Oriented Programming (Java)

## A. Project Overview
This is a simple Java console program for managing vehicles and their drivers. Each vehicle can display its basic details, start and stop its engine in its own way, and store a driver. One driver can also be linked to more than one vehicle.

**Classes in the project:** `Vehicle`, `Car`, `Motorcycle`, `Truck`, `Driver`, `Main`.

**Main OOP concepts used:**
- Abstract class (`Vehicle` defines shared fields and abstract engine methods)
- Inheritance (`Car`, `Motorcycle`, and `Truck` extend `Vehicle`)
- Constructor chaining (`super(brand, year)` inside subclass constructors)
- Method overriding (each subclass has its own `startEngine()` and `stopEngine()`)
- Polymorphism (storing different vehicles in one `Vehicle[]` array and looping through it)
- Object relationships (a `Vehicle` has a `Driver`; one `Driver` can drive several vehicles)
- Null safety (checking if a vehicle has no driver before printing driver info)

## B. Class Hierarchy

### Vehicle
Abstract parent class for all vehicle types.
- **Fields:** `brand` and `year` (`protected`), `driver` (`private`)
- **Constructor:** `Vehicle(String brand, int year)` sets the basic info
- **Abstract methods:** `startEngine()` and `stopEngine()` — declared without a body, so every subclass must implement them
- **Concrete methods:**
  - `displayInfo()` prints `brand` and `year`
  - `setDriver(Driver driver)` and `getDriver()` assign and return the driver
  - `displayDriver()` checks `if (driver != null)` and either prints driver info or `"No driver assigned"`

### Subclasses
All three classes extend `Vehicle` and call `super(brand, year)` in their constructors:
- **Car:** adds `doors` (`int`) and `fuelType` (`String`)
- **Motorcycle:** adds `hasSidecar` (`boolean`)
- **Truck:** adds `capacity` (`double`) and `numAxles` (`int`)

### Overridden Methods
- `startEngine()` and `stopEngine()` are overridden in each subclass using `@Override`
- Each class prints its own specific details (fuel type and doors for `Car`, sidecar status for `Motorcycle`, capacity and axles for `Truck`)

### Driver and Relationships
- **Fields:** `name` and `licenseNumber` (`private`)
- **Method:** `displayDriverInfo()` prints the driver's name and license number
- **Composition / Has-a:** every `Vehicle` holds a reference to a `Driver` object
- **Aggregation:** the same driver (`Alex Kim`) is assigned to both the `Toyota` car and the `Yamaha` motorcycle
- **Null handling:** the `Hyundai` car has no driver assigned, so the program safely prints `"No driver assigned"` instead of throwing a `NullPointerException`

### Access Modifiers
- `private`: used for fields inside `Car`, `Motorcycle`, `Truck`, `Driver`, and for `driver` in `Vehicle` to protect data from direct changes
- `protected`: used for `brand` and `year` in `Vehicle` so subclasses can use them directly
- `public`: used for classes, constructors, and methods accessed from `Main`

## C. How to Compile and Run
From the project root folder:
```bash
cd src
javac *.java
java Main
```

## D. Screenshots
![Console Output](docs/screenshots/console_output.png)

## E. Reflection
Using an abstract parent class made the project much cleaner because I did not have to repeat `brand`, `year`, and driver logic in every vehicle class. Since `startEngine()` and `stopEngine()` are abstract, Java makes sure every subclass implements them.

Polymorphism was the most useful part: putting `Car`, `Motorcycle`, and `Truck` into one `Vehicle[]` array let me run the same loop for all of them while getting different outputs. At first, it was a bit confusing to remember where to put `setDriver()` (`Vehicle` vs `Driver`), how `super()` works in constructors, and how to handle `null` safely. Working with Git branches (`feature/vehicle`, `feature/driver`, `feature/main`) and merging them into `main` also gave me good practice with version control.