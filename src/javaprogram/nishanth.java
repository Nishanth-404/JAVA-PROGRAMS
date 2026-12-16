package javaprogram;

import java.util.Scanner;

public class nishanth {
	public static void maxi() {

		Scanner sc=new Scanner (System.in);
		int a,b,c;
		a=sc.nextInt();
		b=sc.nextInt();
		c=sc.nextInt();
		int max=(a>b)?a:b;
		max=(max>c)?max:c;
	System.out.println(max);	
	}
	public static void evenodd() {
		Scanner sc=new Scanner (System.in);
		System.out.println("enter num:");
		int n=sc.nextInt();
		if(n>0) {
			System.out.print("pos");
		}else {
			System.out.print("neg");
		}
	}
	

	public static void main(String[] args) {
		maxi();
		evenodd();
	}

}
