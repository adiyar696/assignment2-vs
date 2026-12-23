/**
 * Simple self-checking tests (no external libraries needed).
 *
 * <p>Run from the project root:</p>
 * <pre>
 * javac -d out src/*.java test/*.java
 * java -cp out VehicleSystemTest
 * </pre>
 */
public class VehicleSystemTest {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name);
        }
    }

    public static void main(String[] args) {
        // --- each subclass independently + constructor chaining (super) ---
        Car car = new Car("Toyota", 2022, 4, "Petrol");
        check("Car: brand set through super()", car.getBrand().equals("Toyota"));
        check("Car: year set through super()", car.getYear() == 2022);
        check("Car: own fields", car.getDoors() == 4 && car.getFuelType().equals("Petrol"));
        check("Car: invalid doors -> 4", new Car("X", 2020, -1, null).getDoors() == 4);

        Motorcycle moto = new Motorcycle("Yamaha", 2023, true);
        check("Motorcycle: super() + sidecar", moto.getBrand().equals("Yamaha") && moto.hasSidecar());

        Truck truck = new Truck("Volvo", 2021, 25.5, 3);
        check("Truck: super() + own fields",
                truck.getYear() == 2021 && truck.getCapacity() == 25.5 && truck.getNumAxles() == 3);

        ElectricCar ev = new ElectricCar("Tesla", 2024, 4, 75);
        check("ElectricCar: chain ElectricCar->Car->Vehicle",
                ev.getBrand().equals("Tesla") && ev.getFuelType().equals("Electric"));
        check("ElectricCar is a Car and a Vehicle (indirect)", ev instanceof Car && ev instanceof Vehicle);
        check("Null brand becomes Unknown", new Truck(null, 2000, 1, 2).getBrand().equals("Unknown"));

        // --- overridden methods ---
        Vehicle[] all = {car, moto, truck, ev};
        boolean ok = true;
        for (Vehicle v : all) {
            v.startEngine();
            ok &= v.isEngineRunning();
            v.stopEngine();
            ok &= !v.isEngineRunning();
        }
        check("startEngine/stopEngine change state for every type", ok);
        check("getType() overridden",
                car.getType().equals("Car") && moto.getType().equals("Motorcycle")
                && truck.getType().equals("Truck") && ev.getType().equals("ElectricCar"));

        // --- Driver-Vehicle relationships ---
        Driver a = new Driver("A", "L1");
        Driver b = new Driver("B", "L2");
        car.setDriver(a);
        moto.setDriver(a);
        check("Vehicle has its driver (composition)", car.getDriver() == a);
        check("One driver - many vehicles (aggregation)", a.getVehicleCount() == 2 && a.drives(moto));
        car.setDriver(a);
        check("Same driver twice is not duplicated", a.getVehicleCount() == 2);
        car.setDriver(b);
        check("Re-assign removes vehicle from old driver", !a.drives(car) && b.drives(car));
        moto.setDriver(null);
        check("setDriver(null) is safe", moto.getDriver() == null && a.getVehicleCount() == 0);
        truck.displayDriver(); // must not throw NullPointerException
        check("displayDriver() with no driver does not crash", true);

        // --- array processing ---
        check("Array keeps different types",
                all[0] instanceof Car && all[1] instanceof Motorcycle
                && all[2] instanceof Truck && all[3] instanceof ElectricCar);

        System.out.println("\nResult: " + passed + " passed, " + failed + " failed");
        if (failed > 0) {
            System.exit(1);
        }
    }
}
