package Day6_1DArrays;
public class SecondLargest {
    public static int second(int a[]){
        int largest = a[0];
        int secondlargest = -1;
        for(int i = 0; i<a.length; i++){
            if (a[i] > largest) {
                secondlargest = largest;
                largest = a[i];
            }
            if (a[i] < largest && a[i] > secondlargest) {
                secondlargest = a[i];
            }
        }
        return secondlargest;
    }
    public static void main(String[] args) {
        int a[] = {1, 2, 3, 5};
        System.out.println(second(a));
    }
}