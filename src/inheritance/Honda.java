package inheritance;

public class Honda extends Car {

    public Boolean alloyWheel;

    public Honda(String wheelStatus, int noOfWheels, Boolean alloyWheel) {
        // invoking super-class(Car) constructor
        super(wheelStatus, noOfWheels);
        this.alloyWheel = alloyWheel;
    }

    public void setAlloyWheel(Boolean alloyWheel) {
        this.alloyWheel = alloyWheel;
    }

    // overriding toString() method of Car to print more info
    @Override public String toString()
    {
        return (super.toString() + "\nCar alloy wheel: "
                + alloyWheel);
    }
}
