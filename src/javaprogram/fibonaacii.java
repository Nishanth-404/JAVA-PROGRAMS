package day2;

public class fibonaacii {

	public static void main(String[] args) {
		int n=5;
		int f =0;
		int s =1;
		for(int i=0;i<=n;i++) {
			System.out.print(s+" ");
			int next = f+s;
			f=s;
			s=next;
		}

	}

}
