public final class Notification {
    private final String message;
    private final String to; 
    private final String subject;

    public Notification(String message, String to, String subject) {
        this.message = message;
        this.to = to;
        this.subject = subject;
    }

    public String getMessage() { return message; }
    public String getTo() { return to; }
    public String getSubject() { return subject; }
}