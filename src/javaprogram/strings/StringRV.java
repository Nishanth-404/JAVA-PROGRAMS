package String;

public class StringRV {

	public static void main(String[] args) {
		String s="Hello World";
		String res="";
		for(int i=0;i<s.length();i++)
		{
			if(s.charAt(i)=='A' || s.charAt(i)=='a' ||s.charAt(i)=='E' ||s.charAt(i)=='e'||s.charAt(i)=='I'||s.charAt(i)=='i'||s.charAt(i)=='o'||s.charAt(i)=='O'||s.charAt(i)=='U'||s.charAt(i)=='u')
			{
				res=res+'$';
			}
			else {
			res=res+s.charAt(i);}
		}
		System.out.println(res);

	}

}
