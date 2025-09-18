package Day6_1DArrays;
public class CountEvenAndOdd {
    public static void Count(int[] a) {
        int ec = 0;
        int oc = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] % 2 == 0) {
                ec++;
            } else {
                oc++;
            }
        }
        System.out.println("even: "+ec);
        System.out.println("odd: "+oc);
    }
    public static void main(String[] args) {
        int[] a = { 1, 2, 3, 4, 5 };
        Count(a);
    }
}
