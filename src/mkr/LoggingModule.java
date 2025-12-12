package mkr;

import java.io.FileWriter;
import java.io.IOException;

public class LoggingModule implements EventListener {

    @Override
    public void handleEvent(Event event) {
        System.out.println("[LoggingModule] Логую подію: " + event.getMessage());

        try (FileWriter fw = new FileWriter("log.txt", true)) {
            fw.write(event.getType() + " | " + event.getMessage() + "\n");
        } catch (IOException e) {
            System.out.println("Помилка запису в лог: " + e.getMessage());
        }
    }
}

