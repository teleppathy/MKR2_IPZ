package mkr;

public class AuthModule implements EventListener {

    private final EventManager eventManager = EventManager.getInstance();

    public void login(String username) {
        Event event = new Event(
                "login",
                "AuthModule: Користувач " + username + " авторизувався",
                "AuthModule"
        );
        eventManager.notifyAll(event);
    }

    public void logout(String username) {
        Event event = new Event(
                "logout",
                "AuthModule: Користувач " + username + " вийшов",
                "AuthModule"
        );
        eventManager.notifyAll(event);
    }

    public void accessError(String username) {
        Event event = new Event(
                "access_error",
                "AuthModule: Помилка доступу для " + username,
                "AuthModule"
        );
        eventManager.notifyAll(event);
    }

    @Override
    public void handleEvent(Event event) {
    }
}

