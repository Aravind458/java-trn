package Day2_DecisionStatements;
import java.util.Scanner;

public class PositiveorNegative_1 {
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();

        int caseValue;
        if (n < 0) {
            caseValue = -1;  
        } else if (n > 0) {
            caseValue = 1;    
        } else {
            caseValue = 0; 
        }
        switch (caseValue) {
            case -1:
                System.out.println("It is a negative number");
                break;
            case 1:
                System.out.println("It is a positive number");
                break;
            case 0:
                System.out.println("Number is zero");
                break;
            default:
                System.out.println("Unexpected case");
        }
    }
}
