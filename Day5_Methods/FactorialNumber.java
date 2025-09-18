package Day5_Methods;
import java.util.Scanner;
public class FactorialNumber{
    public static int factarial(int n){
        if(n==1|n==0){
            return 1;
        }
return n*factarial(n-1);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(factarial(n));
    }

}