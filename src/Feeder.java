public class Feeder extends ZooEmployee {
    public Feeder(int id, String name, int experience) {
        super(id, name, experience, "Feeding");
    }

    public void feedAnimal(Animal a, Food f) {
        if (this.experience == 1 && a.getSpeciesType() == AnimalType.PREDATOR) {
            return;
        }
        a.feed(f);
    }
}