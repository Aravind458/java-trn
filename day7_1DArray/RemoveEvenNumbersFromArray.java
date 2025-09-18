package day7_1DArray;
import java.util.Scanner;

public class RemoveEvenNumbersFromArray {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		int[] arr=new int[n];
		for (int i=0;i<n;i++) {
			arr[i]=s.nextInt();
		}
		for (int i=0;i<n;i++) {
			if (arr[i]%2==0) {
				arr[i]=Integer.MIN_VALUE;
			}
		}
		int count=0;
		for(int i=0;i<n;i++) {
			if (arr[i]!=Integer.MIN_VALUE) {
				arr[count++]=arr[i];
			}
		}
		while (count<arr.length) {
			arr[count++]=Integer.MIN_VALUE;
		}
		for (int j=0;j<n;j++) {
			System.out.print(arr[j]+" ");
		}
	}
}
