import java.util.Random;

public class BankAccount {
    private long card;
    private double balance;
    private String name;
    private int age;

    public BankAccount(String name, int age, double bal) {
        Random rand = new Random();
        this.balance = bal;
        this.name = name;
        this.age = age;
        this.card = rand.nextLong(1000000000000000L, 10000000000000000L);
    }


    public long getCard() {
        return card;
    }


    public double getBalance() {
        return balance;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void showBalance() {
        System.out.printf("Your balance: %.2f%n", balance);
    }

    public void addBalance(double amount) {
        double posAmount = Math.abs(amount);
        balance += posAmount;
        System.out.printf("Your balance: %.2f%n", balance);
    }

    public void withdrawBalance(double amount) {
        if (amount > balance || amount < 0) {
            System.out.println("Invalid number. Try again");
        } else {
            balance -= amount;
            System.out.printf("You withdraw: %.2f%n", amount);
        }
    }

    public void printAccount() {
        String result = """
                Name: %s
                Age: %d
                Card: %d
                Balance: %f
                
                """;
        System.out.printf(result, name, age, card, balance);
    }

}
