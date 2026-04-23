public class Motorcycle extends Vehicle implements Driveable, Motorized {
    private double fuelLevel;
    private boolean engineStarted;

    public Motorcycle(String brand, String model, int maxSpeed, int capacity, double fuelLevel) {
        super(brand, model, maxSpeed, capacity);
        this.fuelLevel = fuelLevel;
        this.engineStarted = false;
    }

    @Override
    public void displayInfo() {
        System.out.println("Motorcycle: " + brand + " " + model + " | Max Speed: " + maxSpeed + " km/h");
    }

    @Override
    public void currentSpeed() {
        System.out.println("Motorcycle is speeding at 90 km/h.");
    }

    @Override
    public void displayCapacity() {
        System.out.println("Motorcycle capacity: " + capacity + " riders.");
    }

    @Override
    public void startEngine() {
        if (fuelLevel > 0) {
            engineStarted = true;
            System.out.println("Motorcycle engine started. Roar!");
        } else {
            System.out.println("Cannot start motorcycle. Tank is empty!");
        }
    }

    @Override
    public void refuel(double amount) {
        fuelLevel += amount;
        System.out.println("Motorcycle refueled with " + amount + " liters. Current level: " + fuelLevel);
    }

    @Override
    public void displayMaxDistance() {
        // Assuming the motorcycle consumes 4 liters per 100 km
        double distance = (fuelLevel / 4.0) * 100;
        System.out.println("Motorcycle can travel approximately " + String.format("%.2f", distance) + " km with current fuel.");
    }

    @Override
    public void start() {
        if (engineStarted) {
            System.out.println("Motorcycle is now moving.");
        } else {
            System.out.println("Cannot start moving. Start the motorcycle engine first!");
        }
    }

    @Override
    public void stop() {
        System.out.println("Motorcycle has stopped.");
        engineStarted = false;
    }
}