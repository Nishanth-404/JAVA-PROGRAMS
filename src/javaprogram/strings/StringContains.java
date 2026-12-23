package String;

public class StringContains {

	public static void main(String[] args) {
		String s="hello";
		char c='e';
		boolean found=false;
		for(int i=0;i<s.length();i++)
		{
			if(s.charAt(i)==c)
			{
				found=true;
				break;
			}
		}
		System.out.println("Element is found :"+found);
	}

}
