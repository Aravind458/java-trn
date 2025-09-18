package Day4_Patterns;
import java.util.Scanner;
public class HourGlassPattern {
	public static void main(String[] args) { 
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		for (int i=n;i>=2;i--) {
			for (int j=1;j<=n-i;j++) {
				System.out.print(" ");
			}
			for (int k=1;k<=i;k++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		for (int i=1;i<=n;i++) {

			for (int j=1;j<=n-i;j++) {
				System.out.print(" ");
			}
			for (int k=1;k<=i;k++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
}
