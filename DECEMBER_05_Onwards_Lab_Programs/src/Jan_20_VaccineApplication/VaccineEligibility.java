package Jan_20_VaccineApplication;

public class VaccineEligibility
{
     private int age;
     private boolean hasHealthCondition;
     
	public VaccineEligibility(int age, boolean hashHealthCondition) {
		super();
		this.age = age;
		this.hasHealthCondition = hashHealthCondition;
	}
	
	   public boolean isEligible() 
	   {
	        return age >= 18 && (age < 60 || hasHealthCondition);
	    }
}
