class MultipleNotifier implements Notifier {
    List<Notifier> notifiers;
    public MultipleNotifier(List<Notifier> notifiers) {
        this.notifiers = notifiers;
    }

    @Override
    public void send(Notification n) {
        for (Notifier notifier : notifiers) {
            notifier.send(n);
        }
    } //Single notifier object that can trigger all notifiers. 
}