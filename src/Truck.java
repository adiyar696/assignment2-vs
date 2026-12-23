/**
 * A cargo truck. Direct subclass of {@link Vehicle}.
 */
public class Truck extends Vehicle {

    /** Maximum load in tons. */
    private double capacity;

    /** Number of axles. */
    private int numAxles;

    /**
     * Creates a truck; brand and year go to the superclass constructor.
     */
    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year); // constructor chaining
        this.capacity = (capacity >= 0) ? capacity : 0.0;
        this.numAxles = (numAxles >= 2) ? numAxles : 2; // a truck has at least 2 axles
    }

    @Override
    public void startEngine() {
        engineRunning = true;
        System.out.println("  Truck " + brand + ": air pressure OK, diesel engine rumbles to life.");
    }

    @Override
    public void stopEngine() {
        engineRunning = false;
        System.out.println("  Truck " + brand + ": air brakes engaged, engine stopped.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("        Capacity: " + capacity + " t, Axles: " + numAxles);
    }

    @Override
    String getType() {
        return "Truck";
    }

    public double getCapacity() {
        return capacity;
    }

    public int getNumAxles() {
        return numAxles;
    }
}
