package constructor;
class parent{
    parent(){
        System.out.println("no argument");
    }
    parent(String name){
        System.out.println("Parameterized Constructor");
    }
}
public class DefaultConstructor extends parent {
    DefaultConstructor(){
        super();
        System.out.println("this is child class constructor");
    }

    public static void main(String[] args) {

        DefaultConstructor obj = new DefaultConstructor();
    }
}
