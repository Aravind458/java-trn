package Day4_Patterns;

import java.util.Scanner;

public class HollowDiamond {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		for (int i=1;i<=n;i++) {
			for (int j=1;j<=n-i;j++) {
				System.out.print("  ");
			}
			for (int k=1;k<=2*i-1;k++) {
				if (k==1 || k==2*i-2) {
					System.out.print("* ");
				}
				System.out.print("  ");
			}
			System.out.println();
		}
		for (int i=n-1;i>=1;i--) {
			for (int j=n-i;j>=1;j--) {
				System.out.print("  ");
			}
			for (int k=2*i-1;k>=1;k--) {
				if (k==2 || k==2*i-1) {
					System.out.print("* ");
				}
				System.out.print("  ");
			}
			System.out.println();
		}
	}
}

