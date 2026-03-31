class Food {
    private String name;
    private FoodType type;
    private int saturation;

    public Food(String name, FoodType type, int saturation) {
        this.name = name;
        this.type = type;
        this.saturation = saturation;
    }

    public String getName() {
        return name;
    }

    public FoodType getType() {
        return type;
    }

    public int getSaturation() {
        return saturation;
    }
}