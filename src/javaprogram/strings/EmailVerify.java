package String;

import java.util.Scanner;

public class EmailVerify {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String email=sc.nextLine();
		if(email.matches("[a-zA-Z0-9]+@[a-zA-Z]+\\.[a-zA-Z]{2,}"))
		{
			System.out.println("Valid Email");
		}
		else
		{
			System.out.println("InValid Email");
		}

	}

}
