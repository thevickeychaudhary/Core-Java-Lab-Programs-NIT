package com.parameterVariable;

public class Employee {

	private String  firstName;
	private String  lastName;
	private int     employeeId;
	private double  salary;
	private int     noOfProject;
	
	public void setEmployeeData(String firstName, String lastName, int employeeId,double salary,int noOfProject)
	{
		this.firstName = firstName;
		this.lastName = lastName;
		this.employeeId = employeeId;
		this.salary = salary;
		this.noOfProject = noOfProject;
	}
	
	public void CalculateSalary()
	{
		if(noOfProject > 5 && noOfProject < 10)
		{
			salary = salary + 5000;
		}
		else if(noOfProject > 10 && noOfProject < 20)
		{
			salary = salary + 10000;
		}
		else if(noOfProject > 20)
		{
		   salary = salary + 15000;
		}
	}
	
	public void displayDetails()
	{
		System.out.println("Employee first name is : "+firstName);
		System.out.println("Employee last name is : "+lastName);
		System.out.println("Employee salary name is : "+salary);
		System.out.println("Employee no of project is : "+noOfProject);
	}
}
