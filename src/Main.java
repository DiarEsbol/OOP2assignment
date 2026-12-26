public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2021, 5, "Petrol");
        Truck truck = new Truck("Ford", 1999, 100, 3);
        Motorcycle moto = new Motorcycle("Yamaha", 2005, false);
        Car car1 = new Car("Buick", 1953, 3, "Petrol");

        Driver[] drivers = new Driver[3];
        drivers[0] = new Driver("O'Brian", "US123jfk2");
        drivers[1] = new Driver("Jackson", "US149klo1");
        drivers[2] = new Driver("Sullivan", "US967ooo5");

        car.setDriver(drivers[0]);
        truck.setDriver(drivers[1]);
        moto.setDriver(drivers[2]);

        Vehicle[] vehicles = {car, truck, moto, car1};

        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.displayDriver();
            vehicle.stopEngine();
            System.out.println();
        }
    }
}