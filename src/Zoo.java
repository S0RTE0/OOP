public class Zoo {
    private Animal[] animals = new Animal[100];
    private ZooEmployee[] employees = new ZooEmployee[100];
    private int animalCount = 0;
    private int employeeCount = 0;

    public void addAnimal(Animal a) {
        if (animalCount < animals.length) {
            animals[animalCount] = a;
            animalCount++;
        }
    }

    public void addEmployee(ZooEmployee e) {
        if (employeeCount < employees.length) {
            employees[employeeCount] = e;
            employeeCount++;
        }
    }

    public void changeEmployeeExperience(int empId, int newExp) {
        for (int i = 0; i < employeeCount; i++) {
            if (employees[i] != null && employees[i].getId() == empId) {
                employees[i].setExperience(newExp);
                break;
            }
        }
    }

    public static void main(String[] args) {
        Zoo myZoo = new Zoo();

        Lion lion = new Lion("Simba", 5, 190.0, 50, "Sector A");
        Elephant elephant = new Elephant("Dumbo", 10, 4000.0, 80, "Sector B");
        Monkey monkey = new Monkey("Abu", 3, 15.0, 30, "Sector C");

        myZoo.addAnimal(lion);
        myZoo.addAnimal(elephant);
        myZoo.addAnimal(monkey);

        Feeder feeder = new Feeder(1, "John", 1);
        Trainer trainer = new Trainer(2, "Alice", 3);

        myZoo.addEmployee(feeder);
        myZoo.addEmployee(trainer);

        Food meat = new Food("Beef", FoodType.MEAT, 20);
        Food apple = new Food("Apple", FoodType.PLANT, 5);

        feeder.feedAnimal(lion, meat);
        feeder.feedAnimal(elephant, apple);

        myZoo.changeEmployeeExperience(1, 2);
        feeder.feedAnimal(lion, meat);

        trainer.trainAnimal(monkey);
        trainer.tellAboutAnimal(lion);
    }
}