public class Main {
    public static void main(String[] args) {
        Car myCar = new Car("Toyota", "Camry", 220, 5, 10.0);
        Motorcycle myMoto = new Motorcycle("Yamaha", "R1", 299, 2, 5.0);
        Bicycle myBike = new Bicycle("Trek", "Marlin", 40, 1);

        Vehicle[] garage = {myCar, myMoto, myBike};

        for (Vehicle v : garage) {
            testVehicle(v);
        }
    }

    public static void testVehicle(Vehicle v) {
        System.out.println("------------------------------------------------");

        v.displayInfo();
        v.displayCapacity();
        v.currentSpeed();

        if (v instanceof Motorized) {
            Motorized motorVehicle = (Motorized) v;
            motorVehicle.displayMaxDistance();

            if (v instanceof Driveable) {
                ((Driveable) v).start();
            }

            motorVehicle.startEngine();
            motorVehicle.refuel(5.0);
            motorVehicle.displayMaxDistance();
        }

        if (v instanceof Driveable) {
            Driveable driveableVehicle = (Driveable) v;
            driveableVehicle.start();
            driveableVehicle.stop();
        }
        System.out.println("------------------------------------------------\n");
    }
}