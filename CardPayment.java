public class CardPayment implements Payable {
    public void pay(double amount) {
        System.out.println("Successfully paid $" + amount + " using Credit Card.");
    }
}