package inheritanceOops;

class animal{
    void sound(){
        System.out.println("animal make sound : ");
    }
}
class dog extends animal {
    void bark() {
        System.out.println("dog barks");
    }
}


public class inheritancePractice {

    public static void main(String[] args) {
        dog d =new dog();
        d.sound();
        d.bark();
    }

    }

