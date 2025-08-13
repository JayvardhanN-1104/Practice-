package inheritanceOops.multilevel;

 class person{
    void showPersonDetails(){
        System.out.println("person");
    }


 }
class Employee extends person{

    void showPersonDetails(){

        System.out.println("Employee");
    }
}
class Manager extends Employee{

    void showManagerDetail(){
        super.showPersonDetails();

        System.out.println("Manager");
    }
}

public class Displayemp {
    public static void main(String[] args) {
        Manager mm = new Manager();
        mm.showManagerDetail();
        mm.showPersonDetails();
    }
    
}
