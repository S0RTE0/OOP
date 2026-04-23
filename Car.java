public class Car extends Vehicle implements Driveable, Motorized {
    private double fuelLevel;
    private boolean engineStarted;

    public Car(String brand, String model, int maxSpeed, int capacity, double fuelLevel) {
        super(brand, model, maxSpeed, capacity);
        this.fuelLevel = fuelLevel;
        this.engineStarted = false;
    }

    @Override
    public void displayInfo() {
        System.out.println("Car: " + brand + " " + model + " | Max Speed: " + maxSpeed + " km/h");
    }

    @Override
    public void currentSpeed() {
        System.out.println("Car is cruising at 60 km/h.");
    }

    @Override
    public void displayCapacity() {
        System.out.println("Car capacity: " + capacity + " passengers.");
    }

    @Override
    public void startEngine() {
        if (fuelLevel > 0) {
            engineStarted = true;
            System.out.println("Car engine started. Vroom!");
        } else {
            System.out.println("Cannot start car engine. Out of fuel!");
        }
    }

    @Override
    public void refuel(double amount) {
        fuelLevel += amount;
        System.out.println("Car refueled with " + amount + " liters. Current level: " + fuelLevel);
    }

    @Override
    public void displayMaxDistance() {
        double distance = (fuelLevel / 8.0) * 100;
        System.out.println("Car can travel approximately " + String.format("%.2f", distance) + " km with current fuel.");
    }

    @Override
    public void start() {
        if (engineStarted) {
            System.out.println("Car is now moving.");
        } else {
            System.out.println("Cannot start moving. Start the car engine first!");
        }
    }

    @Override
    public void stop() {
        System.out.println("Car has stopped.");
        engineStarted = false;
    }
}