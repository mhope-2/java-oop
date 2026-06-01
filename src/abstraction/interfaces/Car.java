package abstraction.interfaces;

public interface Car {
    void stop();

    default void defaultConcrete() {
        System.out.println("default concrete car method");
    }
}
