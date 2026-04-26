import java.util.ArrayList;
import java.util.List;

public class Creator implements Observable {
    private String nickname;
    private int postCount;
    private List<Observer> subscribers;

    public Creator(String nickname) {
        this.nickname = nickname;
        this.postCount = 0;
        this.subscribers = new ArrayList<>();
    }

    public void add(Observer o) {
        if (!subscribers.contains(o)) {
            subscribers.add(o);
        }
    }

    public void remove(Observer o) {
        subscribers.remove(o);
    }

    public void notifyObservers(String message) {
        for (Observer subscriber : subscribers) {
            subscriber.update(message);
        }
    }

    public void publishPost(String postContent) {
        postCount++;
        String notificationText = "Creator [" + nickname + "] published a new post: " + postContent;
        notifyObservers(notificationText);
    }

    public int getSubscriberCount() {
        return subscribers.size();
    }
}