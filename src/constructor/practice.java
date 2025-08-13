package constructor;
class Student{
    String name;
    int rollNumber;
    Student(String name , int rollNumber){
        this.name = name;
        this.rollNumber = rollNumber;
        System.out.println("Name of the Student "+ name + "Student Roll Number "+ rollNumber);
    }
}
public class practice {
    public static void main(String[] args) {
        Student on = new Student("jayvardhan",1104);
    }

}
