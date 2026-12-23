package String;
import java.util.*;
import java.util.regex.*;
public class REGEX {
	public static void repl()
	{
		String s="ajgd36!@#$%Fgvgr!@#";
		String result=s.replaceAll("[^a-zA-Z0-9]","");
		System.out.println(result);
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String a=sc.nextLine();
		Pattern p=Pattern.compile("[0-9]+");//Storing(that is for creating pattern) 
		Matcher m=p.matcher(a);//Searching
		System.out.println(m.find());
		if(m.find())
		{
			System.out.println(m.group());
		}
		else
		{
			System.out.println();
		}
		repl();
	}
}
