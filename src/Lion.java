public class Lion extends Animal {
    public Lion(String name, int age, double weight, int hungerLevel, String location) {
        super(name, AnimalType.PREDATOR, age, weight, hungerLevel, location);
    }

    public void makeSound() {
        System.out.println("Roar!");
    }

    public void move() {
        System.out.println("Runs fast");
    }
}