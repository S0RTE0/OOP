public abstract class Vehicle {
    protected String brand;
    protected String model;
    protected int maxSpeed;
    protected int capacity;

    public Vehicle(String brand, String model, int maxSpeed, int capacity) {
        this.brand = brand;
        this.model = model;
        this.maxSpeed = maxSpeed;
        this.capacity = capacity;
    }

    public abstract void displayInfo();
    public abstract void currentSpeed();
    public abstract void displayCapacity();
}