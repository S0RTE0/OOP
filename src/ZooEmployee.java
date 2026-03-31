public abstract class ZooEmployee {
    protected int id;
    protected String name;
    protected int experience;
    protected String activityType;

    public ZooEmployee(int id, String name, int experience, String activityType) {
        this.id = id;
        this.name = name;
        this.experience = experience;
        this.activityType = activityType;
    }

    public int getId() {
        return id;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    public void tellAboutAnimal(Animal a) {
        System.out.println(a.getInfo(true));
    }
}