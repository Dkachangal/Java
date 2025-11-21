import java.sql.SQLOutput;

class Main {
    public static void main(String [] args) {
        System.out.println("Hello world OOPS here");

        // creating an object myCar using the 'new' keyword
        Car myCar = new Car("Yellow");
        myCar.speed = 110;


        System.out.println("My Car. speed = " + String.valueOf(myCar.speed));
        System.out.println("My Car. speed = " +myCar.color("Hello") );

        myCar.driving_mes(myCar.speed);

    }
}