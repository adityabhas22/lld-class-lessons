class SmsWrapper implements Notifier {
    private final Notifier notifier;
    public SmsWrapper(Notifier notifier) {
        this.notifier = notifier;
    }

    @Override
    public void send(Notification n) {
        notifier.send(n);
        System.out.println("Sending sms to " + n.getTo() + " with subject " + n.getSubject() + " and message " + n.getMessage());
    }
}