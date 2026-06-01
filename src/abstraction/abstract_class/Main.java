package abstraction.abstract_class;

public class Main {
    public static void main(String[] args) {
        Car car = new Honda();
        car.stop();

        car.defaultConcrete();
    }
}
