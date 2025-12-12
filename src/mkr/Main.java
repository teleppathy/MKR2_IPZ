package mkr;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        EventManager eventManager = EventManager.getInstance();
        
        AuthModule auth = new AuthModule();
        LoggingModule log = new LoggingModule();
        UserInterface ui = new UserInterface();

        eventManager.subscribe(auth);
        eventManager.subscribe(log);
        eventManager.subscribe(ui);

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nОберіть дію:");
            System.out.println("1 - Авторизація");
            System.out.println("2 - Вийти");
            System.out.println("3 - Помилка доступу");
            System.out.println("0 - Завершити");

            System.out.print("Ваш вибір: ");
            String choice = sc.nextLine();

            if (choice.equals("0")) break;

            System.out.print("Введіть ім'я користувача: ");
            String username = sc.nextLine();

            switch (choice) {
                case "1":
                    auth.login(username);
                    break;

                case "2":
                    auth.logout(username);
                    break;

                case "3":
                    auth.accessError(username);
                    break;

                default:
                    System.out.println("Невірний вибір!");
            }
        }
    }
}
