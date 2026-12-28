package weekendprogram;

import java.util.Scanner;

public class touppercase {

	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        int n = sc.nextInt();
	        String arr[] = new String[n];

	        for(int i=0; i<n; i++) {
	            arr[i] = sc.next();
	        }

	        for(int i=0; i<n; i++) {
	            arr[i] = arr[i].toUpperCase();
	            System.out.println(arr[i]);
	        }
	    }

}
