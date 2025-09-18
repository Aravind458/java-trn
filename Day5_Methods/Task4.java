package Day5_Methods;
// Story: You’re designing a digital vault that only unlocks with a special code.
// The code must be an Armstrong number — a number that equals the sum of its digits each raised to the power of the number of digits.

// For example, 153 is an Armstrong number because:
// 1³ + 5³ + 3³ = 153

// Recursive Challenge: Write a recursive function that checks if a number is Armstrong.
import java.util.Scanner;
public class Task4 {
    public static int armstrongSum(int n, int power) {
        if (n == 0) return 0;
        int digit = n % 10;
        return (int)Math.pow(digit, power) + armstrongSum(n / 10, power);
    }
    public static void main(String[] args) {
    	Scanner s=new Scanner(System.in);
        int number = s.nextInt();
        int power = String.valueOf(number).length();
        if (armstrongSum(number, power) == number) {
            System.out.println(number + " is an Armstrong Number.");
        } else {
            System.out.println(number + " is not an Armstrong Number.");
        }
    }
}
