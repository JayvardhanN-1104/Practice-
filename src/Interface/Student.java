package Interface;
interface Printable{
    void printData();
}
interface Showable{
    void showData();
}
class Report implements Showable , Printable{
    @Override
    public void printData() {
        System.out.println("Printed Data is here");

    }

    @Override
    public void showData() {
        System.out.println("Data is showing here");
    }
}

public class Student {
    public static void main(String[] args) {
        Printable p = new Report();
        Showable s = new Report();
    }
}
