package weekendprogram;

import java.util.Scanner;

public class findstingchar {

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        String arr[] = new String[n];

        for(int i=0; i<n; i++) {
            arr[i] = sc.next();
        }

        String search = sc.next();
        boolean found = false;

        for(int i=0; i<n; i++) {
            if(arr[i].equals(search)) {
                found = true;
                break;
            }
        }

        if(found) {
            System.out.println("String Found");
        }
        else {
            System.out.println("String Not Found");
        }
    }

}
