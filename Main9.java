class Notification {

    public void sendNotification() {
        System.out.println("Sending a notification...");
    }
}

class EmailNotification extends Notification {

    @Override
    public void sendNotification() {
        System.out.println("Email Notification Sent Successfully!");
        System.out.println("Message: Your account has been updated.");
    }
}

class SMSNotification extends Notification {

    @Override
    public void sendNotification() {
        System.out.println("SMS Notification Sent Successfully!");
        System.out.println("Message: Your OTP is 123456.");
    }
}

class PushNotification extends Notification {

    @Override
    public void sendNotification() {
        System.out.println("Push Notification Sent Successfully!");
        System.out.println("Message: You have received a new offer!");
    }
}

public class Main9 {

    public static void main(String[] args) {

        Notification notification;

        notification = new EmailNotification();
        System.out.println("--- Email Notification ---");
        notification.sendNotification();

        notification = new SMSNotification();
        System.out.println("\n--- SMS Notification ---");
        notification.sendNotification();

        notification = new PushNotification();
        System.out.println("\n--- Push Notification ---");
        notification.sendNotification();
    }
}

