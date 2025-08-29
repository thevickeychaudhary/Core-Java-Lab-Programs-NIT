package payroll_system;

public class Manager 
{     
	int id;
    String name;
    double basicSalary;
    double HRAPer;
    double DAPer;
    double projectAllowance;
    
    public Manager(String name,double basicSalary, double HRAPer,double DAPer,double projectAllowance)
    {
 	   this.name=name;
 	   this.basicSalary=basicSalary;
 	   this.HRAPer=HRAPer;
 	   this.DAPer=DAPer;
 	   this.projectAllowance=projectAllowance;
    }
    
    
    public double calculateGrossSalary()
    {
 	  double grossSalary=basicSalary+HRAPer+DAPer+projectAllowance;  
 	  return grossSalary;
    }

}
