package polymorphism.dynamic_polymorphism;

public class SMS extends Notification{
    @Override
    public void send() {
        System.out.println("Sending SMS");
    }
}
