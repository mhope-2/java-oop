package polymorphism.dynamic_polymorphism;

public class Main {
    public static void main(String[] args) {
        // email notification
        Notification emailNotification = new Email();
        emailNotification.send();

        // sms notification
        Notification smsNotification = new SMS();
        smsNotification.send();
    }
}
