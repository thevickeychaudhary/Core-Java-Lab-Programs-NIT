package set_a.has_a_relation;

class Person1
{
	String name;
	int age;
	
	public Person1(String name,int age)
	{
		this.name=name;
		this.age=age;
	}
	public void displayDetails()
	{
		System.out.println("Name of the Person = "+name);
		System.out.println("Person age is = "+age);
	}

}
class Student extends Person1
{
	int rollNumber;
	public Student(String name, int age,int rollNumber)
	{
		super(name, age);
		this.rollNumber=rollNumber;
	}
	public void study()
	{
		super.displayDetails();
		System.out.println(name+" is studying");
	}
}
class  Teacher extends Person1
{
	String subject;
	public Teacher(String name, int age,String subject) 
	{
		super(name, age);
	    this.subject=subject;	
	}
	public void teach()
	{
		super.displayDetails();
		System.out.println(name+" is teaching "+subject);
	}
	
}

public class Person
{
	public static void main(String []args)
	{
		Student s1 = new Student ("Vicky Chaudhary",22,143);
		s1.study();
		
		Teacher t1 = new Teacher("Vikram",40,"Java");
		t1.teach();
	}
}

