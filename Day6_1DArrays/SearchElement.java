package Day6_1DArrays;
public class SearchElement {
    public static int Find(int a[], int target) {
        for (int i = 0; i < a.length; i++) {
            if (a[i] == target) {
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int a[] = { 1, 3, 4, 5 };
        System.out.println(Find(a,4));
    }
}
