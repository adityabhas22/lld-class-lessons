class WhatsappWrapper extends WhatsappNotifier implements Notifier {
    Notifier notifier;
    public WhatsappWrapper(Notifier notifier) {
        this.notifier = notifier;
    }

    @Override
    public void send(Notification n) {
        notifier.send(n);
        super.send(n);
    }
}