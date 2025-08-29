package overriding2;

class Doctor extends HospitalStaff 
{
	private String specialization;
	
	public Doctor(String name, int age, String role,String specialization) {
		super(name, age, role);
	this.specialization=specialization;
	}
     
	  public void work()
	    {
		    
	    	//System.out.println(getName()+" is working as a "+getRole()+" with specialization in "+specialization);
	    	System.out.println(super.getName()+" is working as a "+super.getRole()+" with specialization in "+specialization);
	    }

}
