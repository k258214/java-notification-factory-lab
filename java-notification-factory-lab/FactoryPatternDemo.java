public class FactoryPatternDemo {
    public static void main(String[] args) {

        // Array of notifications to send: {channel, recipient, message}
String[][] requests = {
    {"email", "alice@example.com", "Welcome to the course!"},
    {"sms", "+923001234567", "Class starts at 10:00 AM"},
    {"push", "device-abc-123", "Assignment due tomorrow"},
    {"inapp", "user-42", "You have a new badge!"},
    {"fax", "fax-001", "Unsupported example"}
};

        for (String[] req : requests) {
            String channel = req[0];
            String recipient = req[1];
            String message = req[2];

            Notification notifier = NotificationFactory.getNotification(channel);

            if (notifier != null) {
                notifier.send(recipient, message);
            } else {
                System.out.println("No such notification channel: " + channel);
            }
        }
    }
}
