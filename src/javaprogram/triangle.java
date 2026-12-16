package javaprogram;

import java.util.Scanner;

public class triangle {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		int a,b,c;
		a=sc.nextInt();
		b=sc.nextInt();
		c=sc.nextInt();
		
		if(a+b>c&&b+c>a&&a+c>b) {
			System.out.print("triangle is possible");
		}else {
			System.out.print("not");
		}

	}

}
