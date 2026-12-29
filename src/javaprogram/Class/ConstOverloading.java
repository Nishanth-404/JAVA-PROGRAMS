package construstor;
class Student1{
	String name;
	int id,marks;
	Student1()
	{
		id=0;
		name = "Unknown";
		marks=0;
	}
	Student1(String s,int i)
	{
		name=s;
		id=i;
		marks=100;
	}
	Student1(String s,int i,int j)
	{
		name=s;
		id=i;
		marks=j;
	}
	void display()
	{
		System.out.println("Id :"+id+"\nName :"+name+"\nMarks :"+marks);
	}
}
public class ConstOverloading {

	public static void main(String[] args) {
		Student1 s1=new Student1();
		s1.display();
		Student1 s2=new Student1("Nishanth",101);
		s2.display();
		Student1 s3=new Student1("Pavish",111,110);
		s3.display();

	}

}
