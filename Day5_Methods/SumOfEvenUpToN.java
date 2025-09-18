package Day5_Methods;

public class SumOfEvenUpToN {
    public static int sumEvenNumbers(int n) {
        if (n <= 0) {
            return 0;
        }
        if (n % 2 == 0) {
            return n + sumEvenNumbers(n - 2);
        } 
        else {
            return sumEvenNumbers(n - 1);
        }
    }
    public static void main(String[] args) {
        int n = 84279;
        int sum = sumEvenNumbers(n);
        System.out.println("Sum of even numbers up to " + n + " is: " + sum);
    }
}
