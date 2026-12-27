package String;

import java.util.Scanner;

public class MobileNO {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Mobile Number :");
		String mobile=sc.nextLine();
		if(mobile.matches("[0-9]{10}"))
		{
			System.out.println("valid mobile number");
		}
		else
		{
			System.out.println("Invalid mobile number");
		}

	}

}
