package Abstraction;
abstract class abs{
    abstract void test();
    abstract void test1();

}
abstract class aa extends abs{
    abstract void test1();
    abstract void test();
}
 class jj extends aa{
     @Override
     void test() {
         System.out.println("abs");
     }

     @Override
     void test1() {
         System.out.println("aa");
     }

 }

public class AbstractionP {
    public static void main(String[] args) {
        jj jj = new jj();
        jj.test();
        jj.test1();
    }

}
