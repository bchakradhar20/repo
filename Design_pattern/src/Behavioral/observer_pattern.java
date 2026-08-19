package Behavioral;
//one-to-many dependency so when one object changes, dependents are notified.
import java.util.ArrayList;
import java.util.List;

// Observer
interface Subscriber {
    void update(String videoTitle);
}

// Subject (Publisher)
class YouTubeChannel {
    private List<Subscriber> subscribers = new ArrayList<>();

    public void subscribe(Subscriber s) {
        subscribers.add(s);
    }

    public void unsubscribe(Subscriber s) {
        subscribers.remove(s);
    }

    public void uploadVideo(String title) {
        System.out.println("\nChannel uploaded: " + title);
        notifySubscribers(title);
    }

    private void notifySubscribers(String title) {
        for (Subscriber s : subscribers) {
            s.update(title);
        }
    }
}

// Concrete Observers
class MobileUser implements Subscriber {
    private String name;

    public MobileUser(String name) {
        this.name = name;
    }

    public void update(String videoTitle) {
        System.out.println(name + " (Mobile) got notification: " + videoTitle);
    }
}

// Client
public class observer_pattern {
    public static void main(String[] args) {
        YouTubeChannel channel = new YouTubeChannel();

        Subscriber s1 = new MobileUser("Asha");

        channel.subscribe(s1);

        channel.uploadVideo("Observer Pattern in 5 Minutes");
    }
}