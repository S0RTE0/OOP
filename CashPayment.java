public class CashPayment implements Payable {
    public void pay(double amount) {
        System.out.println("Successfully paid $" + amount + " using Cash.");
    }
}