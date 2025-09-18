package Day1_LoopStatements;

import java.util.Scanner;
public class EvenNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int a = sc.nextInt();
        int sum = 0;
        for (int i = 2; i <= a; i += 2) {
            sum += i;
        }
        System.out.println("Sum of even numbers up to " + a + ": " + sum);
    }
}
