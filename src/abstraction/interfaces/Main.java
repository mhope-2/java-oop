package abstraction.interfaces;

public class Main {
    public static void main(String[] args) {
        Car car = new Toyota();
        car.stop();
        car.defaultConcrete();
    }
}
