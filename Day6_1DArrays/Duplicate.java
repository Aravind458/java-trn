package Day6_1DArrays;

import java.util.Arrays;

public class Duplicate {
    public static int[] find(int a[]) {
        int b[] = new int[a.length]; 
        int index = 0;

        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] == a[j]) {
                    b[index++] = a[i]; 
                }
            }
        }
        return b;
    }
    public static void main(String[] args) {
        int a[] = {1, 2, 3, 4, 5, 6, 3};
        System.out.println(Arrays.toString(find(a)));
    }
}
