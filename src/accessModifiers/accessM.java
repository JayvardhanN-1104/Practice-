package accessModifiers;

class p1 {
    public int x = 8;
    protected int y = 39;
    int a = 78;
    private int b  = 45;
    public void access () {
        System.out.println(x);
        System.out.println(y);
        System.out.println(a);
        System.out.println(b);
    }

}
class p2 extends p1{
    private void g1(){
        System.out.println(a);
    }

}
public class accessM {


    public static void main(String[] args) {
        p2 obj = new p2();
        //obj.access();
        System.out.println(obj.a);
    }
}
