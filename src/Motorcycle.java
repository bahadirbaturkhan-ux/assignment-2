public class Motorcycle extends Vehicle {
    private boolean hasSidecar;
    private Driver driver;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " motorcycle: Starting engine...");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " motorcycle: Stopping engine...");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Has sidecar: " + hasSidecar);
        System.out.print("Driver: ");
        if (driver != null) driver.displayDriverInfo();
        else System.out.println("None");
        System.out.println();
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }
}