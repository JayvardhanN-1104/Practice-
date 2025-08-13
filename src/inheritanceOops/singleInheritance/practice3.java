package inheritanceOops.singleInheritance;

class bankAccount{
    int balance = 10000;
    void methodDisplay(){
        System.out.println("Account Balance is : "+balance);
    }
}
class savingAccount extends bankAccount{
    void showIntrest (){
        System.out.println("Total Intrest = 4%");
    }
}
public class practice3 {
    public static void main(String[] args) {
        savingAccount bal = new savingAccount();
        bal.methodDisplay();
        bal.showIntrest();
    }
}
