package Day2_DecisionStatements;

import java.util.Scanner;

public class Temperature {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the temperature");
        int temp = sc.nextInt();
        if (temp >= 40) {
            System.out.println("It is hot");
        } else if (temp > 15 && temp < 40) {
            System.out.println("It is Warm");
        } else {
            System.out.println("It is cold");
        }
    }
}
