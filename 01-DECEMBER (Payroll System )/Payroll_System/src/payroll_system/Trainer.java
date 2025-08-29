package payroll_system;

public class Trainer 
{
	int id;
    String name;
    double basicSalary;
    double HRAPer;
    double DAPer;
    int batchCount;
    double perkPerBatch;
    
    public Trainer(String name,double basicSalary, double HRAPer,double DAPer,int batchCount,double perkPerBatch)
    {
 	   this.name=name;
 	   this.basicSalary=basicSalary;
 	   this.HRAPer=HRAPer;
 	   this.DAPer=DAPer;
 	   this.batchCount=batchCount;
 	   this.perkPerBatch=perkPerBatch;
    }
    
    
    public double calculateGrossSalary()
    {
 	  double grossSalary=basicSalary+HRAPer+DAPer+(batchCount*perkPerBatch);  
 	  return grossSalary;
    }
}
