package accessModifiers;
class used extends p1{
    void meth2(){
        System.out.println(x);
        System.out.println(y);
        System.out.println(a);
        System.out.println("");
    }
}
public class m2 {


    public static void main(String[] args) {
        used obj = new used();
        obj.meth2();

    }
}
