# Assignment 2: Vehicle Management System

**Course:** Object-Oriented Programming
**Topic:** Inheritance and Abstraction
**Language:** Java 17+ (tested on OpenJDK 21)

---

## A. Project Overview

The **Vehicle Management System** is a console application that models a small fleet of vehicles
and the drivers who operate them. Each vehicle can start and stop its engine and show its data,
and every vehicle can be linked to a driver. One driver can be responsible for several vehicles.

The purpose of the project is to show how a class hierarchy removes duplicated code and how one
loop over a `Vehicle[]` array can work with very different objects (cars, motorcycles, trucks).

| Class | Role |
|-------|------|
| `Vehicle` | **Abstract superclass.** Common fields (`brand`, `year`, `engineRunning`, `driver`), abstract methods `startEngine()` / `stopEngine()`, concrete method `displayInfo()`. |
| `Car` | Subclass of `Vehicle`. Adds `doors` and `fuelType`. |
| `Motorcycle` | Subclass of `Vehicle`. Adds `hasSidecar`. |
| `Truck` | Subclass of `Vehicle`. Adds `capacity` and `numAxles`. |
| `ElectricCar` | **Bonus.** Subclass of `Car` (multi-level inheritance). Adds `batteryKWh`. |
| `Driver` | Driver with `name` and `licenseNumber`; keeps the list of vehicles they drive. |
| `Main` | Creates vehicles and drivers, links them, stores the vehicles in a `Vehicle[]` and processes the array in a loop. |

### Summary of OOP concepts used

| Concept | Where it is used |
|---------|------------------|
| **Abstraction** | `Vehicle` is `abstract` and cannot be instantiated. It says *what* every vehicle can do (`startEngine`, `stopEngine`) but leaves *how* to the subclasses. |
| **Inheritance** | `Car`, `Motorcycle`, `Truck` `extends Vehicle`; `ElectricCar extends Car`. They reuse `brand`, `year`, `displayInfo()`, `setDriver()`, etc. |
| **Direct / indirect inheritance** | `Car` inherits from `Vehicle` **directly**. `ElectricCar` inherits from `Car` directly and from `Vehicle` **indirectly**. |
| **Constructor chaining (`super`)** | Every subclass constructor starts with `super(brand, year)`. `ElectricCar` calls `super(brand, year, doors, "Electric")` → `Car` → `Vehicle`. |
| **Method overriding** | `startEngine()`, `stopEngine()`, `displayInfo()`, `getType()` are overridden with `@Override`. |
| **`super.method()`** | Subclasses call `super.displayInfo()` to print the common part and then add their own fields. |
| **Composition** | Each `Vehicle` *has a* `Driver` (field `private Driver driver`). |
| **Aggregation** | One `Driver` holds a `Vehicle[]` array of all vehicles assigned to them. The driver is created separately in `Main` and lives independently of any single vehicle. |
| **Polymorphism** | `Vehicle[] fleet = {car, moto, truck, tesla, scooter}`; the loop calls `v.startEngine()` and Java runs the version of the real object's class. |
| **Encapsulation** | Subclass-specific fields are `private`; common fields are `protected`; data is read through getters. |
| **Null safety** | `displayDriver()` prints "not assigned" when the driver is `null`; constructors replace `null` / blank strings with defaults; `setDriver(null)` safely removes a driver; the main loop skips `null` array slots. |

---

## B. Class Hierarchy

![UML class diagram](docs/uml-diagram.png)

```
Vehicle  (abstract)
├── Car
│   └── ElectricCar      (bonus: multi-level inheritance)
├── Motorcycle
└── Truck

Vehicle  ◆────────◇  Driver
 (each vehicle has 0..1 driver, each driver has 0..* vehicles)
```

### Superclass `Vehicle` (abstract)

| Member | Modifier | Description |
|--------|----------|-------------|
| `brand : String` | `protected` | Manufacturer; subclasses use it in their messages |
| `year : int` | `protected` | Production year |
| `engineRunning : boolean` | `protected` | Engine state, changed by subclasses in `startEngine()` / `stopEngine()` |
| `driver : Driver` | `private` | Assigned driver; changed only through `setDriver()` |
| `Vehicle(String brand, int year)` | `public` | Initializes all fields (`null`/blank brand → `"Unknown"`) |
| `startEngine()` | `public abstract` | Must be implemented by every subclass |
| `stopEngine()` | `public abstract` | Must be implemented by every subclass |
| `displayInfo()` | `public` | Concrete method: prints type, brand and year |
| `getType()` | *default* | Package-private helper returning the type name |
| `setDriver(Driver)` / `getDriver()` | `public` | Assigns a driver and keeps both sides of the link in sync |
| `displayDriver()` | `public` | Prints driver info or "not assigned" |

### Subclasses

| Class | Extra fields | Constructor |
|-------|--------------|-------------|
| `Car` | `private int doors`, `private String fuelType` | `Car(brand, year, doors, fuelType)` → `super(brand, year)` |
| `Motorcycle` | `private boolean hasSidecar` | `Motorcycle(brand, year, hasSidecar)` → `super(brand, year)` |
| `Truck` | `private double capacity`, `private int numAxles` | `Truck(brand, year, capacity, numAxles)` → `super(brand, year)` |
| `ElectricCar` | `private double batteryKWh` | `ElectricCar(brand, year, doors, batteryKWh)` → `super(brand, year, doors, "Electric")` |

### Overridden methods

| Method | `Car` | `Motorcycle` | `Truck` | `ElectricCar` |
|--------|-------|--------------|---------|---------------|
| `startEngine()` | "key turned, Petrol engine starts" | "kick-start, engine roars" | "air pressure OK, diesel engine rumbles" | "power button pressed, motor is on (silent)" |
| `stopEngine()` | "engine stopped, car is parked" | "engine stopped, side stand down" | "air brakes engaged, engine stopped" | "motor off, regenerative brakes saved energy" |
| `displayInfo()` | `super.displayInfo()` + doors, fuel | `super.displayInfo()` + sidecar | `super.displayInfo()` + capacity, axles | `super.displayInfo()` (Car's) + battery |
| `getType()` | `"Car"` | `"Motorcycle"` | `"Truck"` | `"ElectricCar"` |

All overriding methods are marked with `@Override`, so the compiler checks that the signature really matches the superclass method.

### `Driver`

| Member | Modifier | Description |
|--------|----------|-------------|
| `name`, `licenseNumber` | `private` | Driver data |
| `vehicles : Vehicle[]`, `vehicleCount` | `private` | Vehicles assigned to this driver (max 10) |
| `displayDriverInfo()` | `public` | Prints name, license and number of vehicles |
| `displayVehicles()` | `public` | Lists all vehicles of the driver |
| `addVehicle()` / `removeVehicle()` | *default* | Called only by `Vehicle.setDriver()` so the relationship can't get out of sync |
| `drives(Vehicle)` | `public` | Checks whether the driver is assigned to a vehicle |

### Access modifiers used

| Modifier | Symbol | Used for | Why |
|----------|--------|----------|-----|
| `public` | `+` | Classes, constructors, API methods | Must be called from `Main` |
| `protected` | `#` | `brand`, `year`, `engineRunning` in `Vehicle` | Subclasses need direct access to build their messages and change engine state |
| *default* (no modifier) | `~` | `Vehicle.getType()`, `Driver.addVehicle()`, `Driver.removeVehicle()` | Internal helpers: visible inside the package only, not part of the public API |
| `private` | `-` | `Vehicle.driver`, all subclass fields, all `Driver` fields | Full encapsulation: changed only through methods |

---

## C. Instructions to Compile and Run

Requirements: JDK 17 or newer.

```bash
cd src
javac *.java
java Main
```

Or from the project root, keeping `.class` files in a separate folder:

```bash
javac -d out src/*.java
java -cp out Main
```

Run the tests (section 7 of the assignment):

```bash
javac -d out src/*.java test/*.java
java -cp out VehicleSystemTest
```

**IntelliJ IDEA:** open the project folder → right-click `src` → *Mark Directory as* → *Sources Root* → open `Main.java` → click the green ▶ next to `main`.

---

## D. Screenshots

### Program output (`java Main`)

![Program output](docs/screenshots/program_output.png)

The output shows that:

1. Each vehicle in the `Vehicle[]` array runs **its own** `startEngine()` / `stopEngine()` (polymorphism).
2. `displayInfo()` prints the common part from `Vehicle` plus the subclass fields.
3. Arman is assigned to three vehicles and Dana to one (aggregation).
4. The Yamaha has no driver and the program prints "not assigned" instead of crashing (null safety).
5. After the Tesla is re-assigned to Dana, it disappears from Arman's list automatically.

### Test output (`java VehicleSystemTest`)

![Test output](docs/screenshots/test_output.png)

### Testing checklist

| Requirement | Test |
|-------------|------|
| Test each subclass independently | Separate checks for `Car`, `Motorcycle`, `Truck`, `ElectricCar` |
| Overridden methods behave correctly | `startEngine()` sets `engineRunning = true`, `stopEngine()` sets it to `false` for every type; `getType()` returns the right name |
| Constructor chaining with `super` | `brand` and `year` set by `Vehicle`'s constructor are read back from each subclass; `ElectricCar` gets `fuelType = "Electric"` through `Car` |
| Driver–Vehicle relationships | Composition, aggregation, no duplicates, re-assignment, `setDriver(null)`, driver missing |
| Array stores different types | `instanceof` checks on the elements of `Vehicle[]` |
| Loop-based calls run without errors | Loop over the array in both `Main` and the test |

Result: **18 passed, 0 failed**.

---

## E. Reflection

Inheritance made the design much simpler. The fields and methods that every vehicle has (brand,
year, engine state, the driver link and `displayInfo()`) are written only once in `Vehicle`, and
each subclass adds just a few lines for what makes it different. Because `Vehicle` is abstract,
it was possible to keep all vehicles in one `Vehicle[]` array and process them with a single loop.
Adding the bonus `ElectricCar` class took only a few minutes: it extends `Car`, so it automatically
got doors, fuel type, the driver logic and the `displayInfo()` chain. Method overriding is what
made each vehicle behave in its own way: the loop always calls the same `startEngine()`, but a car,
a motorcycle and a truck print different messages. Calling `super.displayInfo()` inside the
overridden versions let me reuse the parent's output instead of copying it.

The access modifiers were the hardest part. At first I made `brand` and `year` `private`, and the
subclasses could not use them in their messages without getters, so I changed them to `protected`.
But `protected` in Java also gives access to every class in the same package, not only to
subclasses, so it is weaker than it looks. For the driver link I kept the field `private`, because
if subclasses could change `driver` directly, the driver's own vehicle list could get out of sync.
Default (package-private) access was useful for `Driver.addVehicle()` and `removeVehicle()`: only
`Vehicle.setDriver()` should call them, and leaving them without a modifier hides them from code
outside the package. The challenge is that in this project all classes are in one default package,
so "default" protects less than it would in a bigger project with several packages; it mostly
documents the intention that these methods are internal.

---

## Repository Structure

```
assignment2-vehicle-system/
├── src/
│   ├── Vehicle.java
│   ├── Car.java
│   ├── Motorcycle.java
│   ├── Truck.java
│   ├── ElectricCar.java      (bonus)
│   ├── Driver.java
│   └── Main.java
├── test/
│   └── VehicleSystemTest.java
├── docs/
│   ├── screenshots/
│   │   ├── program_output.png
│   │   └── test_output.png
│   └── uml-diagram.png
├── README.md
└── .gitignore
```

## Git Workflow

| Branch | Content |
|--------|---------|
| `main` | Working release |
| `feature/vehicle` | Abstract `Vehicle` and subclasses `Car`, `Motorcycle`, `Truck`, `ElectricCar` |
| `feature/driver` | `Driver` class, composition and aggregation |
| `feature/main` | `Main` program, `Vehicle[]` array processing, tests |
| `feature/docs` | README, UML diagram and screenshots |

Each feature branch was merged into `main` with a merge commit (`--no-ff`), so the history shows
where every part of the project was developed.
