package Day6_1DArrays;
import java.util.Arrays;
public class EvenElements {
    public static int[] find(int a[]) {
        int[] b = new int[a.length];  
        for (int i = 0; i < a.length; i++) {
            if (a[i] % 2 == 0) {
                b[i] = a[i];  
            } else {
                b[i] = 0;      
            }
        }
        return b;
    }
    public static void main(String[] args) {
        int a[] = { 1, 2, 3, 4 };
        System.out.println(Arrays.toString(find(a)));
    }
}
