public class Elephant extends Animal {
    public Elephant(String name, int age, double weight, int hungerLevel, String location) {
        super(name, AnimalType.HERBIVORE, age, weight, hungerLevel, location);
    }

    public void makeSound() {
        System.out.println("Trumpet!");
    }

    public void move() {
        System.out.println("Walks slowly");
    }
}