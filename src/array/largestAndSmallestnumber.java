package array;

public class largestAndSmallestnumber {

    public static void main(String[] args) {
        int[] arr = {1,7,6,1,5,8,5,8,9,2,7,9,4,7};
        int largeNum = arr[0];
        int smallNum = arr[0];
         for(int i=0; i<arr.length;i++){
             if(arr[i]<smallNum){
                 smallNum = arr[i];

             }else if (arr[i]>largeNum){
                 largeNum = arr[i];
             }


         }
        System.out.println("Smallest Number :" + smallNum);
        System.out.println("Largest Number :"+ largeNum);
    }
}
