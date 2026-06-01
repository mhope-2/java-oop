package abstraction.interfaces;

public class Toyota implements Car {

    @Override
    public void stop() {
        System.out.println("Toyota is stopping");
    }
}
