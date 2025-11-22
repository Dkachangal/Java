import java.sql.SQLOutput;

class Main {
    public static void main(String [] args) {
        System.out.println("Hello world OOPS here");

        // creating an object myCar using the 'new' keyword
        Car myCar = new Car("Yellow");
        myCar.speed = 110;


        System.out.println("My Car. speed = " + String.valueOf(myCar.speed));
        //System.out.println("My Car. speed = " +myCar.color("Hello") );

        dog myDog = new dog();
        myDog.sound();

        cat myCat = new cat();
        myCat.sound();

        Mobile newPhone = new  Mobile();
        newPhone.callNumber();


    }
}

interface  MobileInterface {
    void callNumber();
}

class Mobile implements MobileInterface {
    @Override
    public void callNumber() {
        System.out.println("Calling ...");
    }
}

class dog  extends animals{
    @Override
    void sound() {
        System.out.println("BARK BARK BARK!!!");
    }
}

class cat extends animals {
    @Override
    void sound() {
        System.out.println("Meow Meow Meow !!!");
    }

}

