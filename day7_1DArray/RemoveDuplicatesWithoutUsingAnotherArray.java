package day7_1DArray;
import java.util.*;

public class RemoveDuplicatesWithoutUsingAnotherArray {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = s.nextInt();
        }
        
//        -----Logic-1----
//        int newLength = n;
//        for (int i = 0; i < newLength; i++) {
//            for (int j = i + 1; j < newLength; j++) {
//                if (arr[i] == arr[j]) {
//                    for (int k = j; k < newLength - 1; k++) {
//                        arr[k] = arr[k + 1];
//                    }
//                    newLength--; 
//                    j--;
//                }
//            }
//        }
//
//        System.out.println(newLength); 
//        for (int i = 0; i < newLength; i++) {
//            System.out.print(arr[i] + " ");
//        }
        
//        ----Logic-2----
//        for (int i=0;i<n;i++) {
//        	for (int j=i+1;j<n;j++) {
//        		if (arr[i]==arr[j]) {
//        			arr[j]=Integer.MIN_VALUE;
//        		}
//        	}
//        }
//        for (int i=0;i<n;i++) {
//        	if (arr[i]!=Integer.MIN_VALUE) {
//        		System.out.print(arr[i]+" ");
//        	}
//        }
        
//        ----Logic-3----
        int newl=0;
        for (int i=0;i<n;i++) {
        	int j;
        	for (j=0;j<newl;j++) {
        		if (arr[i]==arr[j]) {
        			break;
        		}
        	}
        	if (j==newl) {
    			arr[newl++]=arr[i];
    		}
        }
        for (int i=0;i<newl;i++) {
        	System.out.print(arr[i]+" ");
        }
    }
}
