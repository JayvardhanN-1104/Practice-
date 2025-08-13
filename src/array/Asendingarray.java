package array;


public class Asendingarray {
    static void print (int array[]) {
        for (int i = 0; i < array.length; i++) 
        System.out.println(array[i] + "");
    }
    public static void main(String[] args) {
        int array[] = {3,2,6,9,10,1,4,8,5,7};


        for (int i = 0; i< array.length-1;i++){
            for(int j =0; j< array.length-i-1;j++){
                if (array[j] < array[j+1]){
                    //swap;
                    int temp = array[j];
                    array[j]=array[j+1];
                    array[j+1] = temp;
                }

            }
        }
        print(array);

    }
}
