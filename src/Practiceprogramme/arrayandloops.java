package Practiceprogramme;

import java.util.Scanner;

public class arrayandloops {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your number : ");
        int number = scanner.nextInt();
        boolean prime = true;

        if(number<1){
           prime = false;

        }else {
            for(int i =2; number>i; i++){
                if(number%i==0) {
                     prime = false;
                    break;

                }

            }
        }
                if(prime){
                    System.out.println(number + "its a prime number");
                }else{
                    System.out.println(number+"its not a prime number");
                }

    }
}  
