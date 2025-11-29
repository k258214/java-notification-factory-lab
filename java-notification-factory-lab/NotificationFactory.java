public class NotificationFactory {
    public static Notification getNotification(String channel) {

        if (channel == null) return null;

        switch (channel.trim().toUpperCase()) {
            case "EMAIL":
                return new EmailNotification();
            case "SMS":
                return new SMSNotification();
            case "PUSH":
                return new PushNotification();
            case "INAPP":                 // <-- ADD THIS
                return new InAppNotification();
            default:
                return null;
        }
    }
}
