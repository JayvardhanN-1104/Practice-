package Practiceprogramme;
import java.util.Scanner;

public class greatestNumber {
    public static void main(String[] args) {
     Scanner number = new Scanner(System.in);
        System.out.println("First Number :");
        int a = number.nextInt();

        Scanner number1 = new Scanner(System.in);
        System.out.println("Second Number :");
        int b = number1.nextInt();

        Scanner number2 = new Scanner(System.in);
        System.out.println("Third Number :");
        int c = number2.nextInt();

        if (a>b && a>c){
            System.out.println(a +"is the largest number");
        } else if (b > a && b > c) {
            System.out.println(b +"is the largest Number");
        }else {
            System.out.println(c +"is the largest number");
        }
    }
}
