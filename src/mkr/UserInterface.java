package mkr;

public class UserInterface implements EventListener {

    @Override
    public void handleEvent(Event event) {
        switch (event.getType()) {
            case "login":
                System.out.println("[UserInterface] Ласкаво просимо!");
                break;

            case "logout":
                System.out.println("[UserInterface] До побачення!");
                break;

            case "access_error":
                System.out.println("[UserInterface] Помилка доступу!");
                break;

            default:
                System.out.println("[UserInterface] Отримано подію: " + event.getMessage());
        }
    }
}

