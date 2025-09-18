package Day2_DecisionStatements;
import java.util.Scanner;
public class Grades {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the score: ");
        int score = sc.nextInt();
        if (score >= 80 && score<=100) {
            System.out.println("You are passed with A grade");
        } else if(score>=60 && score<80) {
            System.out.println("You are passed with B grade");
        }
        else if(score>=40 && score<60) {
            System.out.println("You are passed with c grade");
        } else {
            System.out.println("You are Failed ");
        }
    }
}
