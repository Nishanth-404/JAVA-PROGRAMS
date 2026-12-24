package String;

import java.util.Scanner;

public class ToggleCharacter {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a String :");
		String s=sc.nextLine();
		String res="";
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			if(Character.isUpperCase(ch))
			{
				res=res+Character.toLowerCase(ch);
			}
			else if(Character.isLowerCase(ch))
			{
				res=res+Character.toUpperCase(ch);
			}
			else
			{
				res=res+ch;
			}
		}
		System.out.println("Result :"+res);

	}

}
