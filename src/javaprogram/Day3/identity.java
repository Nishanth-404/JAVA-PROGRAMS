package weekendprogram;

import java.util.Scanner;

public class identity {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int arr[][] = new int[n][n];

        for(int i=0; i<n; i++) {
            for(int j=0; j<n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        boolean flag = true;

        for(int i=0; i<n; i++) {
            for(int j=0; j<n; j++) {
                if(i==j && arr[i][j]!=1) {
                    flag = false;
                }
                else if(i!=j && arr[i][j]!=0) {
                    flag = false;
                }
            }
        }

        if(flag) {
            System.out.println("Identity Matrix");
        }
        else {
            System.out.println("Not Identity Matrix");
        }
    }


}
