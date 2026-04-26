public class Main {
    public static void main(String[] args) {
        Payable card = new CardPayment();
        Notifiable phone = new PhoneNotification();

        Order order1 = new Order(card, phone);
        order1.addItem("Cappuccino", 4.50);
        order1.addItem("Croissant", 2.50);

        order1.processOrder();

        System.out.println("-----------------------------------");

        Payable cash = new CashPayment();
        Notifiable email = new EmailNotification();

        Order order2 = new Order(cash, email);
        order2.addItem("Espresso", 2.00);

        order2.processOrder();
    }
}