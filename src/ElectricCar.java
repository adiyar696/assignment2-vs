/**
 * An electric car (bonus: multi-level inheritance).
 *
 * <p>Hierarchy: Vehicle -&gt; Car -&gt; ElectricCar. ElectricCar inherits from
 * Car <b>directly</b> and from Vehicle <b>indirectly</b>.</p>
 */
public class ElectricCar extends Car {

    /** Battery capacity in kWh. */
    private double batteryKWh;

    /**
     * Creates an electric car. The constructor chain is
     * ElectricCar -&gt; Car -&gt; Vehicle.
     */
    public ElectricCar(String brand, int year, int doors, double batteryKWh) {
        super(brand, year, doors, "Electric"); // calls Car's constructor
        this.batteryKWh = (batteryKWh > 0) ? batteryKWh : 50.0;
    }

    /** Overrides Car.startEngine(): an electric motor starts silently. */
    @Override
    public void startEngine() {
        engineRunning = true; // protected field from Vehicle (indirect superclass)
        System.out.println("  ElectricCar " + brand + ": power button pressed, motor is on (silent).");
    }

    @Override
    public void stopEngine() {
        engineRunning = false;
        System.out.println("  ElectricCar " + brand + ": motor off, regenerative brakes saved energy.");
    }

    /** Reuses Car.displayInfo() (which reuses Vehicle.displayInfo()). */
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("        Battery: " + batteryKWh + " kWh");
    }

    @Override
    String getType() {
        return "ElectricCar";
    }

    public double getBatteryKWh() {
        return batteryKWh;
    }
}
