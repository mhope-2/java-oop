package abstraction.abstract_class;

public abstract class Car {
    public abstract void stop();

    // abstract classes can have concrete methods
    public void defaultConcrete() {
        System.out.println("default concrete car method");
    }
}