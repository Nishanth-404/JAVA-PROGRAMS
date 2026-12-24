package String;
import java.util.*;
public class RemoveDigitsSymbols {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter String :");
		String s=sc.nextLine();
		String st=s.replaceAll("[^a-zA-Z]","");
		System.out.println(st);
	}
}
