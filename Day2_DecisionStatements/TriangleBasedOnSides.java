package Day2_DecisionStatements;
import java.util.Scanner;

public class TriangleBasedOnSides {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the sides of the Triangle: ");
        int s1 = sc.nextInt();
        int s2 = sc.nextInt();
        int s3 = sc.nextInt();

        if (s1 + s2 > s3 && s1 + s3 > s2 && s2 + s3 > s1) {
            if (s1 == s2 && s1 == s3) {
                System.out.println("Equilateral Triangle");
            } else if (s1 == s2 || s1 == s3 || s2 == s3) {
                System.out.println("isosceles triangle");
            } else {
                System.out.println("Scalene Triangle");
            }
        }else{
            System.out.println("Its not a triangle");
        }
    }
}