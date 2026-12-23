/**
 * A motorcycle. Direct subclass of {@link Vehicle}.
 */
public class Motorcycle extends Vehicle {

    /** true if the motorcycle has a sidecar. */
    private boolean hasSidecar;

    /**
     * Creates a motorcycle; brand and year go to the superclass constructor.
     */
    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year); // constructor chaining
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        engineRunning = true;
        System.out.println("  Motorcycle " + brand + ": kick-start, engine roars - brrrm!");
    }

    @Override
    public void stopEngine() {
        engineRunning = false;
        System.out.println("  Motorcycle " + brand + ": engine stopped, side stand down.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("        Sidecar: " + (hasSidecar ? "yes" : "no"));
    }

    @Override
    String getType() {
        return "Motorcycle";
    }

    public boolean hasSidecar() {
        return hasSidecar;
    }
}
