package Day2_DecisionStatements;

import java.util.Scanner;

public class MultipleCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.println("Enter Second number: ");
        int num2 = sc.nextInt();
        if (num2 == 0) {
            System.out.println("it gives undefined value");
        } else if (num1 % num2 ==0) {
            System.out.println(num1 + " is a multiple of " + num2);
        } else {
            System.out.println(num1 + " is not a multiple of " + num2);
        }
    }
}