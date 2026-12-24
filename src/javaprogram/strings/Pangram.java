package String;
import java.util.*;
public class Pangram {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a Sentence :");
		String sen=sc.nextLine();
		sen=sen.toLowerCase();
		boolean pangram=true;
		for(char ch='a';ch<='z';ch++)
		{
			if(sen.indexOf(ch)==-1)
			{
				pangram=false;
				break;
			}
		}
		if(pangram)
		{
			System.out.println("Pangram");
		}
		else
		{
			System.out.println("Not a Pangram");
		}
	}

}
