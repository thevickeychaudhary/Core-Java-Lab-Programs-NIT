

class Employee1
{
   private String name;
   private int id;
   private double salary;
   
   public Employee1(String name,int id,double salary)
	{
	   this.name=name;
	   this.id=id;
	   this.salary=salary;
	}
	  // Getter for salary
    public double getSalary() {
        return salary;
    }

    // Setter for salary
    public void setSalary(double salary) {
        this.salary = salary;
    }
	
	public void calculateSalary()
	{
	   
	System.out.println("Employee general salary = "+salary);	
		
	}	
}
class Developer extends Employee1
{
	private double hra;
	
	public Developer(String name,int id,double salary,double hra)
	{
		super(name,id,salary);
		this.hra=hra;
	}
	public void calculateSalary()
	{
		super.calculateSalary();
		double updateSalary = getSalary()+hra;
		setSalary(updateSalary); // Update salary using setter
		System.out.println("Developer salary including HRA = "+updateSalary);
	}
	
}

class Manager extends Employee1
{
	private double ta;
	private double fa;
	
	public Manager(String name,int id,double salary,double ta,double fa)
	{
		super(name,id,salary);
		this.ta=ta;
		this.fa=fa;
	}
	public void calculateSalary()
	{
		super.calculateSalary();
		double updateSalary = getSalary()+ta+fa;
		setSalary(updateSalary); // Update salary using setter
		System.out.println("Manager salary including TA and FA = "+updateSalary);
	}
}

public class EmployeeTester
{
	public static void main(String []args)
	{
		Developer d1 = new Developer("Gaurav",120,45000.00,20000.00);
		d1.calculateSalary();
		
		System.out.println("--------------------------------");
		
		Manager m1 = new Manager("Navneet",100,40000.00,10000.00,5000.00);
		m1.calculateSalary();
	}
}