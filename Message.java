import java.util.Date;

public class Message {
    private final String from;
    private final String to;
    private final String text;
    private final Date timestamp = new Date();

    public Message(String from, String to, String text) {
        this.from = from;
        this.to = to;
        this.text = text;
    }

    public String getFrom() { return from; }
    public String getTo() { return to; }
    public String getText() { return text; }
    public Date getTimestamp() { return timestamp; }
}