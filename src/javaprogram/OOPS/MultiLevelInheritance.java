package Inheritance;
class Animal {
	void eat() {
		System.out.println("Im Dog");
	}
}
class naai extends Animal{
	void bark() {
		System.out.println("My rules");
	}
}
class puppy extends naai{
	void pee() {
		System.out.println("New world");
	}
}
public class MultiLevelInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		puppy p=new puppy();
		p.eat();
		p.bark();
		p.pee();

	}

}