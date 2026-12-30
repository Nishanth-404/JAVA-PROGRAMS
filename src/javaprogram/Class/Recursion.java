package method;

import java.util.Scanner;

public class Recursion {
	static int factorial(int a)
	{
		if(a==1)
		{
			return 1;
		}
		else
		{
			return a*factorial(a-1);
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Factorial :");
		int a=sc.nextInt();
		System.out.println("Result :"+factorial(a));
	}

}
