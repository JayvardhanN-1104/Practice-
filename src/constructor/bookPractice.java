package constructor;
class Book{
    String title;
    String author;
    double price;
    Book(){
        System.out.println("No Argument");
    }
    Book(String title,String author,double price){
        this.title = title;
        this.author= author;
        this.price = price;
        System.out.println("Book Name -"+title+"Name of the Author - "+author+" "+"Amount of the Book -" +price);
    }
}
public class bookPractice extends Book{
    bookPractice(double price){
        super("Java learning","Jay",140.0);
        System.out.println("No Argument");
    }
    public static void main(String[] args) {
        bookPractice obj = new bookPractice(150.0);
    }
}
