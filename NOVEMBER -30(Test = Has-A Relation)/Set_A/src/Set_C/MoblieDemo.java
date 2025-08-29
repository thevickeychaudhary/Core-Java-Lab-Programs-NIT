package Set_C;

class SimCard
{   String simName;
	String simNumber;
	
	public SimCard(String simName,String simNumber)
	{
		this.simNumber=simName;
		this.simNumber=simNumber;
	}
	public String getSimNumber() {
		return simNumber;
	}

	public void setSimNumber(String simNumber) {
		this.simNumber = simNumber;
	}
	public String getSimName() {
		return simName;
	}
	public void setSimName(String simName) {
		this.simName = simName;
	}
	@Override
	public String toString() {
		return "SimCard [simName=" + simName + ", simNumber=" + simNumber + "]";
	}


}
class Mobile
{
	    private String brand;//samsung
	    private String model;//A14
	    private int releaseYear1;//2024
	    private SimCard simCard;//
	    
	    public Mobile( String brand,String model,int releaseYear1,SimCard simCard)
	    {
	    	this.brand=brand;
	    	this.model=model;
	    	this.releaseYear1=releaseYear1;
	    	this.simCard=simCard;
	    	
	    }
	    public Mobile(Mobile m1) // copy constructor to create deep copy 
	    {
	    	this.brand=m1.brand;
	    	this.model=m1.model;
	    	this.releaseYear1=m1.releaseYear1;
	    	this.simCard=m1.simCard;
	    	
	    }
		public String getBrand() {
			return brand;
		}
		public void setBrand(String brand) {
			this.brand = brand;
		}
		public String getModel() {
			return model;
		}
		public void setModel(String model) {
			this.model = model;
		}
		public int getReleaseYear1() {
			return releaseYear1;
		}
		public void setReleaseYear1(int releaseYear1) {
			this.releaseYear1 = releaseYear1;
		}
		public SimCard getSimCard() {
			return simCard;
		}
		public void setSimCard(SimCard simCard) {
			this.simCard = simCard;
		}
		
	    @Override
		public String toString() {
			return "Mobile [brand=" + brand + ", model=" + model + ", releaseYear1=" + releaseYear1 + ", simCard="
					+ simCard + "]";
		}
		public void changeSim(SimCard newSimCard)
	    {
	    	setSimCard(newSimCard);
	    }

}

public class MoblieDemo 
{

	public static void main(String[] args)
	{
		SimCard simCard = new SimCard("VI","9875186925");
		
		Mobile mobile = new Mobile("SamSung","A14",2024,simCard);
		Mobile mobile2 =  new Mobile(mobile); // copy data mobile to mobile2 deep copy
		
		SimCard simCard2 = new SimCard("JIO","8209044308");
		mobile.changeSim(simCard2);
		
		System.out.println("Original Sim Card user data :");
		System.out.println(mobile2); // copy data 
		System.out.println("After Changing Sim Card user data ");
		System.out.println(mobile);  // original data after change simcard 
		

	}

}
