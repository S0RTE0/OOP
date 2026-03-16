public class Form {
    private String name;
    private int birthYear;
    private String hobby;
    private boolean isMarried;
    private double salary;

    public Form(String name, int birthYear, String hobby, boolean isMarried, double salary) {
        this.name = name;
        this.birthYear = birthYear;
        this.hobby = hobby;
        this.isMarried = isMarried;
        this.salary = salary;
    }

    public String getName() { return name; }
    public int getBirthYear() { return birthYear; }
    public String getHobby() { return hobby; }
    public boolean isMarried() { return isMarried; }
    public double getSalary() { return salary; }

    public void aboutMyself() {
        System.out.printf("Name: %-10s | Birth Year: %d | Hobby: %-10s | Married: %-5b | Salary: %.2f\n",
                name, birthYear, hobby, isMarried, salary);
    }
}