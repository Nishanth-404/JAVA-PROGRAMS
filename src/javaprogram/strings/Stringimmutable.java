package String;
public class Stringimmutable {
	public static void main(String[] args) {
		String s="hello";
		s=s.concat("World");
		System.out.println(s+"\n"+s.length());
		//s.substring(0);
		//s.length();
		//s.indexOf(0);
		for(int i=0;i<s.length();i++)
		{
			System.out.println(s.charAt(i)+" ");
		}
	}

}
