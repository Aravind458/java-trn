package Day2_DecisionStatements;
import java.util.*;
public class ConstantAndVowels {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the charecter:");
        char ch = sc.next().charAt(0);
        ch = Character.toLowerCase(ch);
        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
            System.out.println(ch+"  is a vowel");
        } else {
            System.out.println(ch+" is a constant");
        }
    }
}
