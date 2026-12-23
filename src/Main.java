public class Main {
    public static void main(String[] args) {

        Driver driver1 = new Driver("Alex Kim", "KZ-12345");
        Driver driver2 = new Driver("Dana Serik", "KZ-67890");


        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Yamaha", 2021, false);
        Truck truck = new Truck("Volvo", 2020, 15.5, 4);
        Car unassignedCar = new Car("Hyundai", 2023, 4, "Hybrid");


        car.setDriver(driver1);
        motorcycle.setDriver(driver1);
        truck.setDriver(driver2);



        Vehicle[] vehicles = {car, motorcycle, truck, unassignedCar};


        for (Vehicle v : vehicles) {
            v.displayInfo();
            v.startEngine();
            v.displayDriver();
            v.stopEngine();
            System.out.println("----------------------------");
        }
    }
}