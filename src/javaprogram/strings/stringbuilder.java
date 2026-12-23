package String;
import java.util.*;
public class stringbuilder {
	public static void main(String[] args) {
		StringBuilder sb=new StringBuilder("Hello ");
		sb.append("World");
		sb.insert(5,"Language");
		System.out.println(sb);
		sb.insert(5,"Language");
		System.out.println(sb);
	}
}
