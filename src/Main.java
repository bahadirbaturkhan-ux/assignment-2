public class Main {
    public static void main(String[] args) {
        System.out.println("Vehicle Management System\n");

        Car car = new Car("Toyota", 2022, 4, "Gas");
        Motorcycle bike = new Motorcycle("Harley", 2021, false);
        Truck truck = new Truck("Volvo", 2023, 15.5, 3);

        Driver driver1 = new Driver("John", "DL123");
        Driver driver2 = new Driver("Maria", "DL456");

        car.setDriver(driver1);
        bike.setDriver(driver2);
        truck.setDriver(driver1);

        Vehicle[] vehicles = {car, bike, truck};

        for (Vehicle v : vehicles) {
            v.startEngine();
            v.displayInfo();
            v.stopEngine();
            System.out.println();
        }
    }
}