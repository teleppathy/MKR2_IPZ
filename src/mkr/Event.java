package mkr;

public class Event {
    private String type;
    private String message;
    private String source;

    public Event(String type, String message, String source) {
        this.type = type;
        this.message = message;
        this.source = source;
    }

    public String getType() {
        return type;
    }

    public String getMessage() {
        return message;
    }

    public String getSource() {
        return source;
    }
}

