package String;

import java.util.Scanner;

class ReplaceChar {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String res=sc.nextLine();
		System.out.println(res.replaceAll("[aeiouAEIOU]","\\$"));
	}
}
