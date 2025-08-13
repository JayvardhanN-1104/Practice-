package constructor;
class student {
    int id;
    int age;

student() {

    System.out.println("this is constructor");

}
student(int id, int age, String name){
    System.out.println("this is parameterized constructor");

}
}
public class first {
    public static void main(String[] args) {
        student obj = new student();
    }
}
