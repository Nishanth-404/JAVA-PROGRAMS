package Inheritance;
class person{
	String name;
	int age;
	person(String name,int age)
	{
		this.name=name;
		this.age=age;
	}
}
class Employee extends person{
	int employeeId;
	double salary;
	Employee(String name,int age,int employeeId,double salary)
	{
		super(name, age);
		this.employeeId=employeeId;
		this.salary=salary;
	}
}
class Manager extends Employee{
	String dept;
	Manager(String name,int age,int employeeId,double salary, String  dept)
	{
		super(name,age,employeeId,salary);
		this.dept=dept;
	}
	void display()
	{
		  System.out.println("Name: " + name);
	      System.out.println("Age: " + age);
	      System.out.println("Employee ID: " + employeeId);
	      System.out.println("Salary: " + salary);
	      System.out.println("Department: " + dept);
	}
}
public class RealTime {

	public static void main(String[] args) {
		Manager m=new Manager("Nishanth",20,1000,10000,"IT");
		m.display();
		

	}

}
