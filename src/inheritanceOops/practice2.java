package inheritanceOops;

import java.sql.SQLOutput;

class vehicle{
    void start (){
        System.out.println("Vehicle is starting...");
    }
}
class car extends vehicle {
    void honk (){
        System.out.println("Car is honking...");
    }
}

public class practice2 {
    public static void main(String[] args) {
        car obj = new car();
        obj.start();
        obj.honk();
    }
}
