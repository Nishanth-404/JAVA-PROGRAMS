package weekendprogram;

import java.util.Scanner;

public class countpanlindrom {

	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        int n = sc.nextInt();
	        String arr[] = new String[n];

	        for(int i=0; i<n; i++) {
	            arr[i] = sc.next();
	        }

	        int count = 0;

	        for(int i=0; i<n; i++) {
	            String rev = "";

	            for(int j=arr[i].length()-1; j>=0; j--) {
	                rev = rev + arr[i].charAt(j);
	            }

	            if(arr[i].equals(rev)) {
	                count++;
	            }
	        }

	        System.out.println(count);
	    }

}
