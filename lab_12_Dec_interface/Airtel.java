package lab_12_Dec_interface;

class Airtel implements SimCardInterface {

	 private String phoneNumber;
	    private boolean isActive;
	    
	    public Airtel(String phoneNumber) 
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
			return "airtel";
			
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
