public class Monkey extends Animal {
    public Monkey(String name, int age, double weight, int hungerLevel, String location) {
        super(name, AnimalType.OMNIVORE, age, weight, hungerLevel, location);
    }

    public void makeSound() {
        System.out.println("Ooh ooh aah aah!");
    }

    public void move() {
        System.out.println("Jumps on trees");
    }
}