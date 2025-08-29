package payroll_system;

public class Sourcing 
{
	int id;
    String name;
    double basicSalary;
    double HRAPer;
    double DAPer;
    int enrollmentTarget;
    int enrollmentReached;
    double perkPerEnrollment;
    
    public Sourcing(String name,double basicSalary, double HRAPer,double DAPer,int enrollmentTarget,int enrollmentReached, double perkPerEnrollment)
    {
 	   this.name=name;
 	   this.basicSalary=basicSalary;
 	   this.HRAPer=HRAPer;
 	   this.DAPer=DAPer;
 	   this.enrollmentTarget=enrollmentTarget;
 	   this.enrollmentReached=enrollmentReached;
 	   this.perkPerEnrollment=perkPerEnrollment;
    }
    
    
    public double calculateGrossSalary()
    {
 	  double grossSalary=basicSalary+HRAPer+DAPer+(((enrollmentReached/enrollmentTarget)*100)*perkPerEnrollment);  
 	  return grossSalary;
    }
}
