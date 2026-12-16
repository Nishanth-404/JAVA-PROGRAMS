package javaprogram;

import java.util.Scanner;

public class days {
	public static void weekdays() {
		Scanner sc = new Scanner (System.in);
		int n=sc.nextInt();
		if(n<=1) {
			System.out.print("Monday");
		}
		else if(n<=2) {
			System.out.print("Tuesday");
		}
		else if(n<=3) {
			System.out.print("Wednesday");
		}
		else if(n<=4) {
			System.out.print("Thursday");
		}
		else if(n<=5) {
			System.out.print("Friday");
		}
		else if(n<=6) {
			System.out.print("Saturday");
		}
		else if(n<=7) {
			System.out.print("Sunday");
		}else {
			System.out.print("invalid");
		}
		
	}

	public static void main(String[] args) {
		weekdays();

	}

}
