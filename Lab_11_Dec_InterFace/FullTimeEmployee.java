package Lab_11_Dec_InterFace;

class FullTimeEmployee implements Employee 
{
    private int employeeId;
    private String employeeName;
    private double monthlySalary;
    private double benefits;
	
    
	
	public FullTimeEmployee(int employeeId, String employeeName, double monthlySalary, double benefits)
	{
		super();
		this.employeeId = employeeId;
		if(employeeName=="")
		{
		    System.out.println("Employee name can not be emppty.");
		    System.exit(0);
		}
		else
		{
		   this.employeeName = employeeName;
		}
		
		if(monthlySalary<0)
		{
			System.out.println("Monthly Salary can not be negative.");
			System.exit(0);
		}
		else
		{
		this.monthlySalary = monthlySalary;
		}
		this.benefits = benefits;
	}

	@Override
	public double calculateSalary()
	{
		
		return monthlySalary+benefits;
	}

	@Override
	public void generatePayroll() 
	{
		System.out.println("Employee Id is : "+employeeId+"\nEmployee Name is : "+employeeName);
		
	}

}
