package array;

public class divisibleby5Notby10 {
    public static void main(String[] args) {
        int arr5[]={5,10,15,20,25,30};
        for(int i=0; i<arr5.length;i++){
            if (arr5[i] %5 ==0 && arr5[i]%10 !=0){
                System.out.println(arr5[i]);
            }

        }
    }
}
