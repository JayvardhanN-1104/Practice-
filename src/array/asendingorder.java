package array;

public class asendingorder {
    public class SortArrayElements {

        public static void main(String[] args) {
            int[] array = {3, 2, 6, 9, 10, 1, 4, 8, 5, 7};


            for (int i = 0; i < array.length; i++) {
                //0 = 3
                for (int j = 1; j < array.length - i - 1; j++) {
                    if (array[i] < array[j]) {
                        int temp = array[i];
                        array[i] = array[j];
                        array[j] = temp;
                    }

                }
            }

            for (int i = 0; i < array.length; i++) {
                System.out.println("Elements in array " + array[i]);
            }


        }
    }
}
