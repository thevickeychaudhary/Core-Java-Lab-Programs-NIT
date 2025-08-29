class Person1
{
	String name;
	int age;
	
	void displayDetails(String name,int age)
	{
		this.name = name;
		this.age = age;
		System.out.println("Person name is :"+name);
		System.out.println("Person age is : " + age);
	}
	   
}
class Employee extends Person1
{
	double salary;
	
	void displayEmployeeDetails(double salary)
	{
		this.salary = salary;
	   System.out.println("Employee salary is :"+salary);	
	}
}
class Person
{
	public static void main (String args[])
	{
		Employee E = new Employee();
		
		E.displayDetails("Vicky",23);
		E.displayEmployeeDetails(2500.00);
	}
	
}