package Day6_1DArrays;

public class SmallestNumber {
    

    public static int ArrayFind(int a[]){
        int max = a[0];
        for (int i = 0; i < a.length; i++) {
            if (a[i] < max) {
                max = a[i];
            }
        }
        return max;
    }
    public static void main(String[] args) {
        int[] a = { 1, 12, 3, 4, 5 };
        System.out.println(ArrayFind(a));
    }
}
