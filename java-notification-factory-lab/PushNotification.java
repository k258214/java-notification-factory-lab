public class PushNotification implements Notification {
    @Override
    public void send(String recipient, String message) {
        System.out.println("[PUSH] To device: " + recipient + " | Message: " + message);
    }
}
