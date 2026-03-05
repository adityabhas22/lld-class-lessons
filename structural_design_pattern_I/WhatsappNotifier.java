class WhatsappNotifier implements Notifier {
    @Override
    public void send(Notification n) {
        System.out.println("Sending whatsapp to " + n.getTo() + " with subject " + n.getSubject() + " and message " + n.getMessage());
    }
}