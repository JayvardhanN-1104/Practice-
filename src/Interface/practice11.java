package Interface;

interface shape {
    void area();
}
class circle implements shape{
    @Override
    public void area() {
        System.out.println("this is circle shape");
    }
}
class rectangle implements shape{
    @Override
    public void area() {
        System.out.println("this is the rectangle shape");
    }
}
public class practice11 {
    public static void main(String[] args) {
        rectangle rectangle = new rectangle();
        circle circle= new circle();
        rectangle.area();
        circle.area();
    }
}
