/**
 * A driver who can be assigned to one or more vehicles.
 *
 * <p><b>Composition (has-a):</b> every {@link Vehicle} has a Driver field.<br>
 * <b>Aggregation:</b> one Driver can be linked to many vehicles. The Driver
 * object exists on its own - it is created in Main and is not destroyed when
 * a vehicle is removed, so the vehicles only "borrow" it.</p>
 */
public class Driver {

    /** Maximum number of vehicles one driver can be assigned to. */
    private static final int MAX_VEHICLES = 10;

    private String name;
    private String licenseNumber;

    /** Vehicles this driver is assigned to (aggregation). */
    private final Vehicle[] vehicles = new Vehicle[MAX_VEHICLES];
    private int vehicleCount = 0;

    public Driver(String name, String licenseNumber) {
        this.name = (name == null || name.isBlank()) ? "Unknown" : name;
        this.licenseNumber = (licenseNumber == null || licenseNumber.isBlank())
                ? "N/A" : licenseNumber;
    }

    /** Prints the driver's name, license and the vehicles they drive. */
    public void displayDriverInfo() {
        System.out.println("  Driver: " + name + " | License: " + licenseNumber
                + " | Vehicles assigned: " + vehicleCount);
    }

    /** Prints every vehicle of this driver. */
    public void displayVehicles() {
        System.out.println("  " + name + " drives " + vehicleCount + " vehicle(s):");
        for (int i = 0; i < vehicleCount; i++) {
            System.out.println("    - " + vehicles[i]);
        }
    }

    /**
     * Adds a vehicle to this driver's list. Package-private (default access):
     * it is called by {@link Vehicle#setDriver(Driver)} so that both sides of
     * the relationship stay consistent; Main should use setDriver instead.
     *
     * @return true if the vehicle was added
     */
    boolean addVehicle(Vehicle vehicle) {
        if (vehicle == null || drives(vehicle)) {
            return false; // null or already in the list
        }
        if (vehicleCount >= MAX_VEHICLES) {
            System.out.println("  Warning: " + name + " cannot drive more than "
                    + MAX_VEHICLES + " vehicles.");
            return false;
        }
        vehicles[vehicleCount++] = vehicle;
        return true;
    }

    /** Removes a vehicle from the list (package-private, used by Vehicle). */
    boolean removeVehicle(Vehicle vehicle) {
        for (int i = 0; i < vehicleCount; i++) {
            if (vehicles[i] == vehicle) {
                // shift the rest of the array one step to the left
                for (int j = i; j < vehicleCount - 1; j++) {
                    vehicles[j] = vehicles[j + 1];
                }
                vehicles[--vehicleCount] = null;
                return true;
            }
        }
        return false;
    }

    /** @return true if this driver is assigned to the given vehicle */
    public boolean drives(Vehicle vehicle) {
        for (int i = 0; i < vehicleCount; i++) {
            if (vehicles[i] == vehicle) {
                return true;
            }
        }
        return false;
    }

    public String getName() {
        return name;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public int getVehicleCount() {
        return vehicleCount;
    }
}
