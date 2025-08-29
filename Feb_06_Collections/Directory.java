package Feb_06_Collections;

import java.util.ArrayList;

public class Directory
{
   
	 @SuppressWarnings("unused")
	private ArrayList<Employee> employees;

	public Directory() {
		employees = new ArrayList<>();
	}
	 
	

	public void addEmployee(Employee employee)
	{
		employees.add(employee);
	}
	
	public void displayEmployees()
	{
		if(employees.isEmpty())
		{
			System.out.println("No employee directory is available ");
		}
		else
		{
			for(Employee employee : employees)
			{
				System.out.println(employee);
			}
		}
	}
	 
	public void updateEmployee(int index, String name,String position ,double salary)
	{
		if(index >=0 && index < employees.size())
		{
			Employee employee = employees.get(index);
			employee.setName(name);
			employee.setPosition(position);
			employee.setSalary(salary);
			System.out.println("Employee details update successfully !");
		}
		else
		{
			System.out.println("Invalid index : Employee not found");
		}
	}
	public void deleteEmployee(int index)
	{
		if(index >=0 && index < employees.size())
		{
			employees.remove(index);
			System.out.println("Employee remove successfully !");
		}
		else
		{
			System.out.println("Invalid index : Employee not found");
		}
	}
}

