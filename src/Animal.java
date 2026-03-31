public abstract class Animal {
    private String name;
    private AnimalType speciesType;
    private int age;
    private double weight;
    private int hungerLevel;
    private String location;

    public Animal(String name, AnimalType speciesType, int age, double weight, int hungerLevel, String location) {
        this.name = name;
        this.speciesType = speciesType;
        this.age = age;
        this.weight = weight;
        this.hungerLevel = hungerLevel;
        this.location = location;
    }

    public AnimalType getSpeciesType() {
        return speciesType;
    }

    public abstract void makeSound();

    public abstract void move();

    public void feed(Food food) {
        feed(food, 1);
    }

    public void feed(Food food, int quantity) {
        if (this.speciesType == AnimalType.PREDATOR && food.getType() == FoodType.PLANT) {
            return;
        }
        if (this.speciesType == AnimalType.HERBIVORE && food.getType() == FoodType.MEAT) {
            return;
        }
        this.hungerLevel -= (food.getSaturation() * quantity);
        if (this.hungerLevel < 0) {
            this.hungerLevel = 0;
        }
    }

    public String getInfo() {
        return name + " (" + speciesType + ")";
    }

    public String getInfo(boolean fullInfo) {
        if (!fullInfo) {
            return getInfo();
        }
        return name + " | Type: " + speciesType + " | Age: " + age + " | Weight: " + weight + " | Hunger: " + hungerLevel + " | Location: " + location;
    }
}