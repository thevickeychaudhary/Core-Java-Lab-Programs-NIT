package lab_12_Dec_interface;

class Jio implements SimCardInterface
{
    private String phoneNumber;
    private boolean isActive;
    
    public Jio(String phoneNumber) 
    {
        this.phoneNumber = phoneNumber;
        this.isActive = false;
    }
    
	@Override
	public String gettingPhoneNumber() 
	{
		return phoneNumber;
	  	
	}

	@Override
	public String networkProvider()
	{
		return "jio";
		
	}

	@Override
	public void activate() 
	{
		isActive = true;
        System.out.println("Jio SIM activated.");
		
	}
	  @Override
	    public void deactive() {
	        isActive = false;
	        System.out.println("Jio SIM deactivated.");
	    }
	
}

