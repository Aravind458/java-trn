package Day1_LoopStatements;
import java.util.*;
public class MultiplesOf7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i <= 100; i++) {
            if (i % 7 ==0) {
                System.out.println(i);
            }
        }
    }
}