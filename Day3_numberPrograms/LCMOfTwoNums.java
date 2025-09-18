import java.util.Scanner;

public class LCMOfTwoNums {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int i = 1;
        int lcm;
        int max = Math.max(n1,n2);
        while(true){
            int mul = max *i;
            if(mul%n1==0 && mul%n2==0){
                System.out.println(mul);
                lcm=mul;
                break;
            }
            i++;

        }
    }
}
