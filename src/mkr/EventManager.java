package mkr;

import java.util.ArrayList;
import java.util.List;

public class EventManager {

    private static EventManager instance;
    private final List<EventListener> subscribers = new ArrayList<>();

    private EventManager() {}

    public static EventManager getInstance() {
        if (instance == null) {
            instance = new EventManager();
        }
        return instance;
    }

    public void subscribe(EventListener listener) {
        subscribers.add(listener);
    }

    public void unsubscribe(EventListener listener) {
        subscribers.remove(listener);
    }

    public void notifyAll(Event event) {
        for (EventListener listener : subscribers) {
            listener.handleEvent(event);
        }
    }
}

