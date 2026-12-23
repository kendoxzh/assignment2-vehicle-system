# Vehicle Management System (Assignment 2)

## 1. Project Overview
The **Vehicle Management System** is a console-based Java application designed to demonstrate core Object-Oriented Programming (OOP) principles: abstraction, inheritance, method overriding, runtime polymorphism, encapsulation, and object relationships (composition/aggregation).

The system models a hierarchy of vehicles (`Car`, `Motorcycle`, and `Truck`) inheriting shared structure and behavior from an abstract superclass (`Vehicle`), while associating vehicles with `Driver` objects and safely handling unassigned (`null`) references.

---

## 2. Class Hierarchy

```text
          Vehicle (abstract) ──────────► Driver
           ├── Car                        (has-a / aggregation)
           ├── Motorcycle
           └── Truck

          Main (entry point & polymorphic execution)
```

### Classes Summary
* **`Vehicle` (Abstract Superclass):** Defines common fields (`brand`, `year`, `driver`), a shared constructor, concrete methods (`displayInfo()`, `setDriver()`, `getDriver()`, `displayDriver()`), and abstract methods (`startEngine()`, `stopEngine()`).
* **`Car` (Subclass of `Vehicle`):** Adds `doors` (`int`) and `fuelType` (`String`). Calls `super(brand, year)` and overrides `startEngine()` and `stopEngine()`.
* **`Motorcycle` (Subclass of `Vehicle`):** Adds `hasSidecar` (`boolean`). Calls `super(brand, year)` and overrides `startEngine()` and `stopEngine()`.
* **`Truck` (Subclass of `Vehicle`):** Adds `capacity` (`double`) and `numAxles` (`int`). Calls `super(brand, year)` and overrides `startEngine()` and `stopEngine()`.
* **`Driver`:** Stores driver details (`name`, `licenseNumber`) and provides `displayDriverInfo()`.
* **`Main`:** Instantiates drivers and vehicles, links them via `setDriver()`, stores all vehicles in a `Vehicle[]` array, and executes methods polymorphically in a loop.

---

## 3. OOP Concepts Demonstrated

### Abstraction
`Vehicle` is declared as `abstract` because a generic vehicle cannot be instantiated on its own. It defines a behavioral contract through the abstract methods `startEngine()` and `stopEngine()`, forcing every subclass to provide its own implementation while sharing concrete logic such as `displayInfo()`.

### Inheritance & Constructor Chaining
`Car`, `Motorcycle`, and `Truck` inherit from `Vehicle` using the `extends` keyword. Each subclass reuses the parent's initialization logic by calling `super(brand, year)` as the first statement in its constructor, avoiding code duplication.

### Method Overriding & Runtime Polymorphism
Every subclass implements `startEngine()` and `stopEngine()` with the `@Override` annotation to provide vehicle-specific behavior. In `Main`, instances of `Car`, `Motorcycle`, and `Truck` are stored in a single `Vehicle[]` array. Iterating over this array and invoking `v.startEngine()` / `v.stopEngine()` demonstrates dynamic dispatch (runtime polymorphism): the JVM calls the appropriate subclass method at runtime.

### Composition, Aggregation & Null Safety
* **Has-a Relationship:** Each `Vehicle` holds a reference to a `Driver` object (`private Driver driver`).
* **Aggregation:** `Driver` objects are created independently in `Main` and assigned via `setDriver()`. A single driver (`Alex Kim`) is associated with multiple vehicles (`Toyota` and `Yamaha`), proving that `Driver` instances can exist independently of any single `Vehicle`.
* **Safe `null` Handling:** The `displayDriver()` method checks `if (driver != null)` before calling `driver.displayDriverInfo()`. If no driver is assigned (demonstrated by the `Hyundai` car), the program prints `"No driver assigned"` instead of throwing a `NullPointerException`.

### Encapsulation & Access Modifiers
* **`private`:** Used for subclass-specific fields (`doors`, `fuelType`, `hasSidecar`, `capacity`, `numAxles`), `Driver` fields (`name`, `licenseNumber`), and `Vehicle.driver` to enforce encapsulation and restrict direct external modification. Access to `driver` is controlled through `getDriver()` and `setDriver()`.
* **`protected`:** Used for `brand` and `year` in `Vehicle` so that subclasses (`Car`, `Motorcycle`, `Truck`) can access them directly when overriding methods, while keeping them hidden from unrelated classes outside the package.
* **`public`:** Used for classes, constructors, and methods that form the public interface used by `Main`.
* *(Note: Package-private / `default` access is not explicitly used on fields here in favor of stricter `private` and `protected` encapsulation.)*

---

## 4. Project Structure

```text
assignment2-vehicle-system/
├── src/
│   ├── Vehicle.java
│   ├── Car.java
│   ├── Motorcycle.java
│   ├── Truck.java
│   ├── Driver.java
│   └── Main.java
├── docs/
│   └── screenshots/
│       └── console_output.png
├── .gitignore
└── README.md
```

---

## 5. How to Compile and Run

### Using the Command Line (Terminal)
From the root directory of the repository:

```bash
javac src/*.java
java -cp src Main
```

### Using IntelliJ IDEA
1. Open the project folder in IntelliJ IDEA.
2. Open `src/Main.java`.
3. Click the green **Run** icon next to `public static void main(String[] args)` (or press `Shift + F10`).

---

## 6. Console Output

The screenshot below shows the polymorphic execution of all vehicles in the `Vehicle[]` array, the shared driver assignment (`Alex Kim` driving both `Toyota` and `Yamaha`), and the null-safe output (`No driver assigned`) for the unassigned `Hyundai` car:

![Console Output](docs/screenshots/console_output.png)

---

## 7. Reflection
Implementing this system clarified how abstraction and inheritance eliminate repetitive code: common properties (`brand`, `year`, `driver`) and null-safe driver display logic only needed to be written once in `Vehicle`. Using `super()` ensured proper parent initialization across subclasses, while storing heterogeneous objects inside a single `Vehicle[]` array demonstrated how polymorphism simplifies scaling the system—adding a new vehicle type (such as `Bus`) would require only a new subclass without modifying the loop in `Main`.