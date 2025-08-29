package Set_C;

class Employee 
{
	String name;
	int employeeId;
	
	public Employee(String name,int employeeId)
	{
		this.name=name;
        this.employeeId=employeeId;		
	}
	
	public void displayDetails()
	{
		System.out.println("Empoyee name = "+name+"\n EmployeeId is = "+employeeId);
	}
}

class Manager extends Employee
{

	public Manager(String name, int employeeId) 
	{
		super(name, employeeId);
	
	}
	public void assignTask()
	{
		super. displayDetails();
		System.out.println(name+" is Assinging task");
	}
	
}
class Developer extends  Employee

{
       public Developer(String name, int employeeId)
        {
		    super(name, employeeId);
		
     	}
       public void writeCode()
       {
    	   super. displayDetails();
    	   System.out.println(name+" is writting code");
       }
}

class Intern extends Employee
{

	public Intern(String name, int employeeId) 
	{
		super(name, employeeId);
		
	}
	public void learn()
	{
		super. displayDetails();
		System.out.println(name+" is learning");
	}
	
}
public class EmployeeDemo
{

	public static void main(String[] args) 
	{
		
	      Manager m1 = new Manager("Vicky Chaudhary",101);	
	      m1.assignTask();
	      Developer d1 = new Developer("Navneet",102);
	      d1.writeCode();
	      Intern I1 =  new Intern("Sateesh",103);
	      I1.learn();
	    		  

	}

}
