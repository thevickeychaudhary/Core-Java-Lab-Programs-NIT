package Lab_11_Dec_InterFace;

public class EmployeeDemo {

	public static void main(String[] args)
	{
	   FullTimeEmployee fe = new FullTimeEmployee(12,"Vicky",-5,35000.00);
	     
	   fe.generatePayroll();
	   System.out.println("Employee Total Monthly Salary : "+fe.calculateSalary());
	   

	}

}
