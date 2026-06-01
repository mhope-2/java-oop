package inheritance;

public class Car {
    private String wheelStatus;
    private final int noOfWheels;

    public Car(String wheelStatus, int noOfWheels) {
        this.wheelStatus = wheelStatus;
        this.noOfWheels = noOfWheels;
    }

    public void applyBrake() {
        this.wheelStatus = "Stop";
        System.out.println("Stop the car using break");
    }

    // toString() method to print info of Car
    public String toString()
    {
        return ("No of wheels in car: " + noOfWheels + "\n"
                + "Status of the wheels: " + wheelStatus);
    }
}
