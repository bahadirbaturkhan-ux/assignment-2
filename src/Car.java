public class Car extends Vehicle {
    private int doors;
    private String fuelType;
    private Driver driver;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        this.doors = doors;
        this.fuelType = fuelType;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " car: Starting engine...");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " car: Stopping engine...");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Doors: " + doors + ", Fuel: " + fuelType);
        System.out.print("Driver: ");
        if (driver != null) driver.displayDriverInfo();
        else System.out.println("None");
        System.out.println();
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }
}