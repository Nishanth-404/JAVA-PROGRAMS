package String;
import java.util.*;
public class RemoveBrackets {
	public static void main(String[] args) {
		Scanner Sc=new Scanner(System.in);
		System.out.print("Enter the expression :");
		String s=Sc.nextLine();
		s=s.replaceAll("[{}()\\[\\]]"," ");
		System.out.println("Result :"+s);
	}
}