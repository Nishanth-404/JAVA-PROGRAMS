package Inheritance;

class dad{
	private int money=20000;
	void showmoney()
	{
		System.out.println("Dad has Rs:"+money);
	}
}
class son extends dad{
	void sooon()
	{
		System.out.print("Using Dads Money :)\nDad :(");
	}
}



public class SingleInheritance {

	public static void main(String[] args) {
		son d=new son();
		d.showmoney();
		d.sooon();

	}

}
