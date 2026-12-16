package javaprogram;


import java.util.Scanner;

public class validcheck {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int d = sc.nextInt();
        int m = sc.nextInt();
        int y = sc.nextInt();

        if (m >= 1 && m <= 12 && d >= 1 && d <= 31) {

            if (m == 2 && d > 29)
                System.out.println("Invalid Date");

            else if (m == 2 && d == 29 && y % 4 != 0)
                System.out.println("Invalid Date");

            else if ((m == 4 || m == 6 || m == 9 || m == 11) && d > 30)
                System.out.println("Invalid Date");

            else
                System.out.println("Valid Date");

        } else {
            System.out.println("Invalid Date");
        }
    }
}

