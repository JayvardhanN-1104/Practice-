package array;

public class practiceArray {
    public static void main(String[] args) {
        int arrs[] ={23,12,6,7,15,3,2,56};
        int min = arrs[0];
        int max = arrs[0];
        for (int i =0; i<arrs.length; i++) {
            if (arrs[i]<max){
                max = arrs[i];
            } else if (arrs[i]>min) {
                min=arrs[i];

            }
        }
        System.out.println("max number"+max);
        System.out.println("min number"+min);
    }
}
