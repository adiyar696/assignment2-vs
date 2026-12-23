/**
 * Abstract superclass of every vehicle in the Vehicle Management System.
 *
 * <p>It stores the data that all vehicles share (brand, year, driver) and
 * defines the behaviour every vehicle must have. The engine logic is different
 * for every kind of vehicle, so {@link #startEngine()} and {@link #stopEngine()}
 * are abstract and must be implemented by the subclasses.</p>
 *
 * <p>Access modifiers used here:</p>
 * <ul>
 *   <li>{@code protected} - {@code brand}, {@code year}, {@code engineRunning}:
 *       subclasses (Car, Motorcycle, Truck, ElectricCar) can read them directly.</li>
 *   <li>{@code private} - {@code driver}: only Vehicle itself can change it,
 *       subclasses must use {@link #getDriver()} / {@link #setDriver(Driver)}.</li>
 *   <li>default (no modifier) - {@link #getType()}: visible only inside the
 *       same package (all classes of this project are in the default package).</li>
 * </ul>
 */
public abstract class Vehicle {

    /** Manufacturer name, e.g. "Toyota". */
    protected String brand;

    /** Year of production. */
    protected int year;

    /** true while the engine is running; changed by startEngine()/stopEngine(). */
    protected boolean engineRunning;

    /** Driver assigned to this vehicle (may be null if nobody is assigned yet). */
    private Driver driver;

    /**
     * Creates a vehicle. Called by every subclass through {@code super(brand, year)}.
     *
     * @param brand manufacturer name (null or blank becomes "Unknown")
     * @param year  production year
     */
    public Vehicle(String brand, int year) {
        this.brand = (brand == null || brand.isBlank()) ? "Unknown" : brand;
        this.year = year;
        this.engineRunning = false;
        this.driver = null;
    }

    // ---------- abstract methods (no body - each subclass decides) ----------

    /** Starts the engine in a way specific to the concrete vehicle. */
    public abstract void startEngine();

    /** Stops the engine in a way specific to the concrete vehicle. */
    public abstract void stopEngine();

    // ---------- concrete methods (shared by all subclasses) ----------

    /** Prints the brand and year of the vehicle. */
    public void displayInfo() {
        System.out.println("  [" + getType() + "] Brand: " + brand + ", Year: " + year);
    }

    /**
     * Returns a short name of the vehicle type. Has default (package-private)
     * access: it is an internal helper and is not part of the public API.
     * Subclasses in the same package override it.
     */
    String getType() {
        return "Vehicle";
    }

    // ---------- association with Driver ----------

    /**
     * Assigns a driver to this vehicle and keeps both sides of the
     * relationship in sync (the driver also remembers this vehicle).
     * Passing null removes the current driver.
     */
    public void setDriver(Driver newDriver) {
        if (this.driver == newDriver) {
            return; // nothing changes
        }
        if (this.driver != null) {
            this.driver.removeVehicle(this); // old driver no longer drives it
        }
        this.driver = newDriver;
        if (newDriver != null) {
            newDriver.addVehicle(this);
        }
    }

    /** @return the assigned driver, or null if there is none */
    public Driver getDriver() {
        return driver;
    }

    /** Prints information about the driver, safely handling a missing driver. */
    public void displayDriver() {
        if (driver == null) {
            System.out.println("  Driver: not assigned");
        } else {
            driver.displayDriverInfo();
        }
    }

    // ---------- getters ----------

    public String getBrand() {
        return brand;
    }

    public int getYear() {
        return year;
    }

    public boolean isEngineRunning() {
        return engineRunning;
    }

    @Override
    public String toString() {
        return getType() + " " + brand + " (" + year + ")";
    }
}
