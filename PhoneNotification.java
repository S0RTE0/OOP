public class PhoneNotification implements Notifiable {
    public void send(String message) {
        System.out.println("SMS sent to phone: " + message);
    }
}