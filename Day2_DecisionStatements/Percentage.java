package Day2_DecisionStatements;
import java.util.Scanner;
public class Percentage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the score");
        double score = sc.nextInt();
        int total = 100;
        double Percent = (score / total) * 100;
        System.out.println(Percent);
        if (Percent > 50) {
            System.out.println("Passes");
        } else {
            System.out.println("Failed");
        }
    }
    
}
