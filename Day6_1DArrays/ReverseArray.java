package Day6_1DArrays;
import java.util.Arrays;
public class ReverseArray {
    public static int[] Reverse(int a[]) {  
        int start = 0;
        int end = a.length - 1;
        while (start < end) {
            int temp = a[start];
            a[start] = a[end];
            a[end] = temp;
            start++;
            end--;
        }
        return a;  
    }
    public static void main(String[] args) {
        int a[] = { 1, 2, 3, 4, 5 };
        System.out.println(Arrays.toString(Reverse(a)));
    }
}
