package day2;

public class primenumer {

	public static void main(String[] args) {
		int n=7;
		boolean found = true;
		
		for(int i=2;i<n;i++) {
			if(n%i==0) {
				found =false;
				break;
			}
		}
		System.out.print(found);

	}

}
