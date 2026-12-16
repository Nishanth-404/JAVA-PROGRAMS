package javaprogram;

import java.util.Scanner;

public class hour {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		int h,m;
		h=sc.nextInt();
		m=sc.nextInt();
		
		if(h>=0&& h<=24|| m>=0&&m<=60) {
			System.out.print("valid");
		}else {
			System.out.print("not valid");
		}

	}

}
