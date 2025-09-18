package Day5_Methods;
import java.util.Scanner;
// Story: You’re helping a secret agent choose a secure code.
// The code must be a prime number — a number greater than 1 that has no divisors other than 1 and itself.

// Recursive Challenge: Write a recursive function to check if a number is prime.
public class Task3 {
    public static boolean isPrime(int n, int divisor) {
        if (n <= 2) {
            return (n == 2);
        }
        if (n % divisor == 0) {
            return false;
        }
        if (divisor * divisor > n) {
            return true;
        }
        return isPrime(n, divisor + 1);
    }
    public static void main(String[] args) {
    	Scanner s=new Scanner(System.in);
        int number = s.nextInt();
        if (isPrime(number, 2)) {
            System.out.println(number + " is a Prime Number.");
        } else {
            System.out.println(number + " is not a Prime Number.");
        }
    }
}
