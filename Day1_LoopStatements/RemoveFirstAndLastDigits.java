package Day1_LoopStatements;

import java.util.Scanner;

public class RemoveFirstAndLastDigits {
	public static void main(String[]args) {
		Scanner s = new Scanner(System.in);
		int n = s.nextInt();
		char [] ch = String.valueOf(n).toCharArray();
		for(int i = 1; i< ch.length-1;i++) {
			System.out.print(ch[i]);
		}
	}
}
