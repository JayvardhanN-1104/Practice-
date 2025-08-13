package array;

public class arraydivide {
    public static void main(String[] args) {
        int arr[] ={6,12,7,8,18,20};
        int count =0;
        for ( int i = 0; i<arr.length;i++){
            if(arr[i]%2 ==0 && arr[i]%3 ==0){
                count++;
                System.out.println(count);
            }
        }
    }
}
