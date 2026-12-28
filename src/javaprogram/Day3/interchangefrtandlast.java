package weekendprogram;

import java.util.Scanner;

public class interchangefrtandlast {

	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        int n = sc.nextInt();
	        int arr[][] = new int[n][n];

	        for(int i=0; i<n; i++) {
	            for(int j=0; j<n; j++) {
	                arr[i][j] = sc.nextInt();
	            }
	        }

	        for(int j=0; j<n; j++) {
	            int temp = arr[0][j];
	            arr[0][j] = arr[n-1][j];
	            arr[n-1][j] = temp;
	        }

	        for(int i=0; i<n; i++) {
	            for(int j=0; j<n; j++) {
	                System.out.print(arr[i][j] + " ");
	            }
	            System.out.println();
	        }
	    }

}
