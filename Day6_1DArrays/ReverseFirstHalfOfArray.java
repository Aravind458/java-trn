package Day6_1DArrays;

import java.util.Scanner;

public class ReverseFirstHalfOfArray {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		int[] arr=new int[n];
		for (int a=0;a<n;a++) {
			arr[a]=s.nextInt();
		}
		int i=0,j=n/2-1;
		while(i<j) {
			int temp=arr[i];
			arr[i]=arr[j];
			arr[j]=temp;
			i++;
			j--;
		}
		for (int k=0;k<n;k++) {
			System.out.print(arr[k]+" ");
		}
	}
}
