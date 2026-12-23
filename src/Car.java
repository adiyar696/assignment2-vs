/**
 * A passenger car. Direct subclass of {@link Vehicle}.
 */
public class Car extends Vehicle {

    /** Number of doors. */
    private int doors;

    /** Fuel type, e.g. "Petrol", "Diesel", "Electric". */
    private String fuelType;

    /**
     * Creates a car. The common part (brand, year) is passed to the
     * superclass constructor with {@code super(brand, year)}.
     */
    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);                         // constructor chaining
        this.doors = (doors > 0) ? doors : 4;      // invalid value -> default 4 doors
        this.fuelType = (fuelType == null || fuelType.isBlank()) ? "Petrol" : fuelType;
    }

    @Override
    public void startEngine() {
        engineRunning = true; // protected field inherited from Vehicle
        System.out.println("  Car " + brand + ": key turned, " + fuelType
                + " engine starts - vroom!");
    }

    @Override
    public void stopEngine() {
        engineRunning = false;
        System.out.println("  Car " + brand + ": engine stopped, car is parked.");
    }

    /** Shows the common info from Vehicle and then the car-specific fields. */
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("        Doors: " + doors + ", Fuel: " + fuelType);
    }

    @Override
    String getType() {
        return "Car";
    }

    public int getDoors() {
        return doors;
    }

    public String getFuelType() {
        return fuelType;
    }
}
