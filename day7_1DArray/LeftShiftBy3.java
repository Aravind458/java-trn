package day7_1DArray;
import java.util.*;

public class LeftShiftBy3 {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		int a[]=new int[n];
		for (int i=0;i<n;i++) {
			a[i]=s.nextInt();
		}
		int times=s.nextInt();
		for (int b=0;b<times;b++) {
			int first=a[0];
			for (int i=0;i<n-1;i++) {
				a[i]=a[i+1];
			}
			a[n-1]=first;
		}	
		System.out.print(Arrays.toString(a));
	}
}
