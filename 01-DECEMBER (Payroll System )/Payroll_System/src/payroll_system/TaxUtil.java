package payroll_system;


public class TaxUtil
{
     public double calCulateTax()
     {
    	 if( e1.calculateGrossSalary() <= 0) 
    	 {
    		 System.out.println("Salary components must be non-negative.");
    	 }
    	 else if( e1.calculateGrossSalary() > 30000 )
    	 {
    		 System.out.println("Tax is 30%");
    	 }
    	 else
    	 {
    		 System.out.println("Tax is 5%");
    	 }
     }
}
