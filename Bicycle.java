public class Bicycle extends Vehicle implements Driveable {

    public Bicycle(String brand, String model, int maxSpeed, int capacity) {
        super(brand, model, maxSpeed, capacity);
    }

    @Override
    public void displayInfo() {
        System.out.println("Bicycle: " + brand + " " + model + " | Max Speed: " + maxSpeed + " km/h");
    }

    @Override
    public void currentSpeed() {
        System.out.println("Bicycle is pedaling at 15 km/h.");
    }

    @Override
    public void displayCapacity() {
        System.out.println("Bicycle capacity: " + capacity + " person.");
    }

    @Override
    public void start() {
        System.out.println("You started pedaling the bicycle.");
    }

    @Override
    public void stop() {
        System.out.println("You used the brakes. Bicycle stopped.");
    }
}