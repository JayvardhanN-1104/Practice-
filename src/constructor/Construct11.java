package constructor;
class jay{//same name as that of class name
    public jay(){ //no return type required and
        // have any access modifier but cannot have non-access modifiers
        System.out.println("jay");
    }
}
public class Construct11 {
    public static void main(String[] args) {
        jay obj = new jay();//called automatically when an object is created. no need to create reference.

    }
}
