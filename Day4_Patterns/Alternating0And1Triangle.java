package Day4_Patterns;
import java.util.Scanner;
public class Alternating0And1Triangle {
	public static void main(String[] args) {
		Scanner s =new Scanner(System.in);
		int n=s.nextInt();
		for (int i=1;i<=n;i++) {
			for (int j=i;j<n;j++) {
				System.out.print(" ");
			}
			for (int k=1;k<=i;k++) {
				if (k%2==1) {
					System.out.print("1 ");
				}else {
					System.out.print("0 ");
				}
			}
			System.out.println();
		}
	}
}
