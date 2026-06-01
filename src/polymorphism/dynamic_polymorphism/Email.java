package polymorphism.dynamic_polymorphism;

public class Email extends Notification{
    @Override
    public void send() {
        System.out.println("Sending email");
    }
}
