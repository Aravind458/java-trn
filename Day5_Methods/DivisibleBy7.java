package Day5_Methods;
import java.util.Scanner;
public class DivisibleBy7 {
    public static int multiply(int n) {
        if (n <= 0) {
            return 0;
        }
        int res = n % 10 * multiply(n / 10);
        if (res % 7 == 0) {
            return 1;
        } else {
            return 0;
        }
    }
    public static void main(String[] args) {
        if(multiply(107) ==1){
            System.out.println("Magical");
        } else {
            System.out.println("Not Magical");
        }
    }
}
