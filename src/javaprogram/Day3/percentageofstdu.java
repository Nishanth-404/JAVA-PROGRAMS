package weekendprogram;

import java.util.Scanner;

public class percentageofstdu {

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int arr[] = new int[n];

        for(int i=0; i<n; i++) {
            arr[i] = sc.nextInt();
        }

        int count = 0;

        for(int i=0; i<n; i++) {
            if(arr[i] > 75) {
                count++;
            }
        }

        double per = (double) count / n * 100;

        System.out.println(per + "%");
    }

}
