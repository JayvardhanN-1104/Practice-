package Practiceprogramme;

import java.util.Scanner;

public class conditional {
    public static void main(String[] args) {
        int[] arr = {3,5,8,2,7,10,1};
        int sum = 0;
       /* for ( int i=0; i<arr.length;i++){
            if(arr[i]%2 !=0 ){
                sum = arr[i]+sum;
                System.out.println("Odd elements in array"+ arr[i]);
            }

        }
        System.out.println("sum of Odd elements"+" "+ sum);*/



        for (int i =0; i<arr.length; i++){
            sum = sum+arr[i];
        }
        System.out.println("sum of all elements is = " + sum);
    }

    }



