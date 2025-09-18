package Day5_Methods;
import java.util.Scanner;
public class ReverseANumberJUsingRecursion {
    public static int reverseNumber(int n, int rev) {
        if (n == 0) {
            return rev;
        }
        rev = rev * 10 + n % 10;
        return reverseNumber(n / 10, rev);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(reverseNumber(n, 0));
    }
}