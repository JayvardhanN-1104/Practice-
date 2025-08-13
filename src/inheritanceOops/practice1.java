package inheritanceOops;
interface grandParent {

    void showmessage ();
}
interface parent{
    void showmessage ();

    }
class child {
    void displayMessage (){

        System.out.println("this is the child class ");

    }
}

public class practice1 {
    public static void main(String[] args) {
        child obj =new child();

    }
}
