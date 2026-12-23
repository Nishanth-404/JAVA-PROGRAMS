package String;
import java.util.*;
public class StringPalindrome {
	public static void main(String[] args) {
		String s="malayalam";
		int len=s.length()-1;
		boolean rev=true;
		for(int i=0;i<s.length();i++)
		{
			if(s.charAt(i)!=s.charAt(len))
			{
				rev=false;
				break;
			}
			len--;
		
		}
		if(rev)
		{
			System.out.println("Palindrome");
		}
		else
		{
			System.out.println("Not Palindrome");
		}
	}

}
