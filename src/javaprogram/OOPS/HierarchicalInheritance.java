package Inheritance;
class Animal4{
	void eat() {
		System.out.println("This animal eats");
	}
}
class Dog2 extends Animal4{
	void bark() {
		System.out.println("Dog barks");
	}
}
class Cat extends Animal4{
	void meow() {
		System.out.println("cat can meow");
	}
}
public class HierarchicalInheritance {
	public static void main(String[] args) {
		Dog2 d1=new Dog2();
		d1.eat();
		d1.bark();
		Cat c1=new Cat();
		c1.eat();
		c1.meow();

	}

}