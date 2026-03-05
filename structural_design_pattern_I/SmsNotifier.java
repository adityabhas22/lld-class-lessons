class SmsNotifier implements Notifier {
    @Override
    public void send(Notification n) {
        System.out.println("Sending sms to " + n.getTo() + " with subject " + n.getSubject() + " and message " + n.getMessage());
    }
}