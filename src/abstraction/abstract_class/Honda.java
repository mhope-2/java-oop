package abstraction.abstract_class;

public class Honda extends Car {

    @Override
    public void stop() {
        System.out.println("Honda::Stop");
        System.out.println("Mechanism to stop the car using the leg break");
    }
}
