public class Driver {
    private String name;
    private String license;

    public Driver(String name, String license) {
        this.name = name;
        this.license = license;
    }

    public void displayDriverInfo() {
        System.out.println(name + " (License: " + license + ")");
    }
}