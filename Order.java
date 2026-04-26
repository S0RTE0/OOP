import java.util.ArrayList;
import java.util.List;

public class Order implements Orderable {
    private List<String> items;
    private double totalAmount;
    private Payable paymentMethod;
    private Notifiable notificationMethod;

    public Order(Payable paymentMethod, Notifiable notificationMethod) {
        this.items = new ArrayList<>();
        this.totalAmount = 0.0;
        this.paymentMethod = paymentMethod;
        this.notificationMethod = notificationMethod;
    }

    public void addItem(String itemName, double price) {
        items.add(itemName);
        totalAmount += price;
    }

    public void processOrder() {
        System.out.println("Items in order: " + items);
        System.out.println("Total amount: $" + totalAmount);

        paymentMethod.pay(totalAmount);
        notificationMethod.send("Your order has been confirmed!");
    }
}