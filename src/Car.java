public class Car extends Vehicle {
    private int doors;
    private String fuelType;


    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        this.doors = doors;
        this.fuelType = fuelType;
    }

    @Override
    public void startEngine() {
        System.out.println("Car " + brand + " (Fuel Type: " + fuelType + ", Doors: " + doors + ") engine started.");
    }

    @Override
    public void stopEngine() {
        System.out.println("Car " + brand + " engine stopped");
    }
}



