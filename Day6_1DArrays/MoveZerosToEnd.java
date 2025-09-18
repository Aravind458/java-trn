package Day6_1DArrays;

import java.util.Arrays;

public class MoveZerosToEnd {

    public static void moveZerosToEnd(int[] a) {   
        int index = 0;  
        for (int i = 0; i < a.length; i++) {
            if (a[i] != 0) {
                a[index] = a[i];
                index++;
            }
        }
        while (index < a.length) {
            a[index] = 0;
            index++;
        }
    }

    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 12, 0, 5};

        moveZerosToEnd(arr);

        System.out.println(Arrays.toString(arr));
    }
}
