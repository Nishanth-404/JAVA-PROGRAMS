package weekendprogram;

import java.util.Scanner;

public class countendingchar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        String arr[] = new String[n];

        for(int i=0; i<n; i++) {
            arr[i] = sc.next();
        }

        char ch = sc.next().charAt(0);
        int count = 0;

        for(int i=0; i<n; i++) {
            if(arr[i].charAt(arr[i].length()-1) == ch) {
                count++;
            }
        }

        System.out.println("" + count);
    }
}