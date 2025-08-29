package com.multiple;

class Person   // base class
{
	String name;
	int age;
	
	public Person(String name,int age)   // constructor
	{
		this.name = name;
		this.age = age;
	}
	
	
	public void displayInfo()   // method
	{
		System.out.println("Name of the Person : "+name);
		System.out.println("Age of the Person : "+age);
	}
}

class Employee extends Person
{
	
	String employeeId;
	
	public Employee(String name,int age,String employeeId)  // constructor
	{ 
		super(name,age);
		this.employeeId = employeeId;
		
	}
	
	public void displayEmployeeInfo()    // method
	{
		displayInfo();
		System.out.println("Employee id is : "+employeeId);
	}
}
class Manager extends Employee
{
    String departmentName;
    
	public Manager(String name, int age, String employeeId,String departmentName)
	{
		super(name, age, employeeId);
		this.departmentName = departmentName;
	
	}
	
	public void dislayManagerInfo()
	{
		displayEmployeeInfo();
		System.out.println("Department name of the manager is : "+departmentName);
	}
	
}
public class MultipleDemo1
{
    public static void main (String []args)
    {
    	
    	
    	
    	Manager m1 = new Manager("Vicky",23,"Abc","Alpha");
    	m1.dislayManagerInfo();
    }
}
