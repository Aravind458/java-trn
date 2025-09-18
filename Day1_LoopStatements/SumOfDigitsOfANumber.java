package Day1_LoopStatements;

import java.util.Scanner;

public class SumOfDigitsOfANumber {
	public static void main(String[] args) {
		Scanner s =new Scanner(System.in);
		int n=s.nextInt();
		char[] ch=String.valueOf(n).toCharArray();
		int sum=0;
		for (int i=0;i<ch.length;i++) {
			sum=sum+Integer.parseInt(String.valueOf(ch[i]));
		}
		System.out.println(sum);
	}
}