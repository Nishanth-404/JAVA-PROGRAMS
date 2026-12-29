package construstor;

class Student{
	int id;
	String name;
	Student(int i,String j)
	{
		id=i;
		name=j;
		display(id,name);
	}
	void display(int i,String j)
	{
		System.out.println("ID :"+id+"\nName :"+name);
	}
}
public class ConstructorParameter {

	public static void main(String[] args) {
		Student s1=new Student(101,"Nishanth");
		Student s2=new Student(102,"Arun");
		Student s3=new Student(103,"Anu");

	}

}
