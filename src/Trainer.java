public class Trainer extends ZooEmployee {
    public Trainer(int id, String name, int experience) {
        super(id, name, experience, "Training");
    }

    public void trainAnimal(Animal a) {
        if (this.experience == 1 && a.getSpeciesType() == AnimalType.PREDATOR) {
            return;
        }
        a.move();
        a.makeSound();
    }
}