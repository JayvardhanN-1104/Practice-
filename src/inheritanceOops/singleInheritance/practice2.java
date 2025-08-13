package inheritanceOops.singleInheritance;

class Employee{
    int salary = 50000;
    void showSalary(){
        System.out.println(salary);
    }

}
class Manager extends Employee{
}
public class practice2 {
    public static void main(String[] args) {
        Manager manage = new Manager();
        manage.showSalary();

    }
}
