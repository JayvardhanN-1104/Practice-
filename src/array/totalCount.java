package array;

public class totalCount {
    public static void main(String[] args) {
       int number[] = {10,15,20,22,25,30,40};
       int count =0;
       for(int i=0; i<number.length;i++){
           if(number[i]%2==0 && number[i]%5==0){
               System.out.println("Divisible by 2 and 5 : "+number[i]);
               count++;
           }
       }

        System.out.println("total count : "+count);
    }
}
