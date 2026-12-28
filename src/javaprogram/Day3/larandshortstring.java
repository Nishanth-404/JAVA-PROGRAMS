package weekendprogram;

import java.util.Scanner;

public class larandshortstring {

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        String arr[] = new String[n];

        for(int i=0; i<n; i++) {
            arr[i] = sc.next();
        }

        String max = arr[0];
        String min = arr[0];

        for(int i=1; i<n; i++) {
            if(arr[i].length() > max.length()) {
                max = arr[i];
            }

            if(arr[i].length() < min.length()) {
                min = arr[i];
            }
        }

        System.out.println("Longest: " + max);
        System.out.println("Shortest: " + min);
    }

}
