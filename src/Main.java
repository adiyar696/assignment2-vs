/**
 * Entry point of the Vehicle Management System.
 *
 * <p>Creates vehicles and drivers, links them, stores all vehicles in one
 * {@code Vehicle[]} array and processes the array with a loop
 * (polymorphism: the same call runs different overridden code).</p>
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("===== VEHICLE MANAGEMENT SYSTEM =====");

        // 1. Create objects of every subclass
        Car car = new Car("Toyota Camry", 2022, 4, "Petrol");
        Motorcycle moto = new Motorcycle("Harley-Davidson", 2019, true);
        Truck truck = new Truck("Volvo FH16", 2021, 25.5, 3);
        ElectricCar tesla = new ElectricCar("Tesla Model 3", 2024, 4, 75.0); // bonus subclass
        Motorcycle scooter = new Motorcycle("Yamaha", 2023, false);           // no driver yet

        // 2. Create Driver objects
        Driver arman = new Driver("Arman Seitkali", "KZ-1234567");
        Driver dana = new Driver("Dana Nurlanovna", "KZ-7654321");

        // 3. Assign drivers to vehicles
        //    Arman drives three vehicles -> one Driver, many Vehicles (aggregation)
        car.setDriver(arman);
        moto.setDriver(arman);
        tesla.setDriver(arman);
        truck.setDriver(dana);
        // scooter is left without a driver to show safe null handling

        // 4. Array of Vehicle references holding different subclass objects
        Vehicle[] fleet = {car, moto, truck, tesla, scooter};

        // 5. Loop over the array: start, show info, stop
        System.out.println("\n----- Processing the fleet -----");
        for (int i = 0; i < fleet.length; i++) {
            Vehicle v = fleet[i];
            if (v == null) {
                continue; // safe handling of empty array slots
            }
            System.out.println("\nVehicle #" + (i + 1));
            v.startEngine();   // dynamic binding: Car/Motorcycle/Truck version
            v.displayInfo();
            v.stopEngine();
        }

        // 6. Driver information for each vehicle
        System.out.println("\n----- Drivers of each vehicle -----");
        for (Vehicle v : fleet) {
            System.out.println(v + ":");
            v.displayDriver(); // prints "not assigned" when driver is null
        }

        // Aggregation from the driver's side
        System.out.println("\n----- Vehicles of each driver -----");
        arman.displayVehicles();
        dana.displayVehicles();

        // Re-assigning a vehicle: the old driver's list is updated automatically
        System.out.println("\n----- Re-assigning Tesla to Dana -----");
        tesla.setDriver(dana);
        arman.displayVehicles();
        dana.displayVehicles();

        System.out.println("\n===== END OF PROGRAM =====");
    }
}
