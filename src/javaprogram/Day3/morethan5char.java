package weekendprogram;

import java.util.Scanner;

public class morethan5char {

	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        int n = sc.nextInt();
	        String arr[] = new String[n];

	        for(int i=0; i<n; i++) {
	            arr[i] = sc.next();
	        }

	        int count = 0;

	        for(int i=0; i<n; i++) {
	            if(arr[i].length() > 5) {
	                count++;
	            }
	        }

	        System.out.println(count);
	    }

}
