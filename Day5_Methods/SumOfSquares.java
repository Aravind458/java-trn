package Day5_Methods;

public class SumOfSquares {
    public static int sum(int n) {
        if (n == 0) {
            return 0;
        }
        int d = n % 10;
        return d * d + sum(n / 10);

    }
    public static void main(String[] args) {
        System.out.println(sum(12));
    }
}
