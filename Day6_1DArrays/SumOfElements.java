package Day6_1DArrays;

public class SumOfElements {
  
    public static int sumArray(int[] a) {
        int sum = 0;
        for (int i=0; i < a.length; i++) {
            sum =sum+ a[i];
        }
        return sum;
    }

    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};
        int total = sumArray(numbers);
        System.out.println("The sum of the array elements is: " + total);
    }
    
}