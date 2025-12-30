public class Truck extends Vehicle {
    private double capacity;
    private int axles;
    private Driver driver;

    public Truck(String brand, int year, double capacity, int axles) {
        super(brand, year);
        this.capacity = capacity;
        this.axles = axles;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " truck: Starting engine...");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " truck: Stopping engine...");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Capacity: " + capacity + " tons, Axles: " + axles);
        System.out.print("Driver: ");
        if (driver != null) driver.displayDriverInfo();
        else System.out.println("None");
        System.out.println();
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }
}