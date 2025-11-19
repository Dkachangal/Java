public class Car {
    // Both Fields and Methods Encapsulated in a class

    // Fields of Car
    int speed;
    private String color = "Red";

    // Methods of Car
    void driving_mes(int speed) {
        if (speed >= 100) {
            System.out.println("Driving the car at " + speed);
        }
    }

    //constructor
    public Car (String color) {
        this.color = color;
    }
    void setSpeed(int speed) {
        this.speed = speed;
    }

}
