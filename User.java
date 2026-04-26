public class User implements Observer {
    private String username;

    public User(String username) {
        this.username = username;
    }

    public void update(String message) {
        System.out.println("Notification for " + username + ": " + message);
    }
}