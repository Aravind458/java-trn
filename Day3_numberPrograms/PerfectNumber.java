import java.util.Scanner;

public class PerfectNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int original=n;
        int sum=0;
        for(int i=1;i<=Math.sqrt(n);i++){
            sum+=i;
            if((n!=(n/i))&&(i!=(n/i))){
                sum+=(n/i);
            }
        }
        if(original==sum){
            System.out.println("Perfect Number");
        }else{
            System.out.println("Not a perfect Number");
        }
    }
}